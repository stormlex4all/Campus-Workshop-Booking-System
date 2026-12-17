package org.example.campusworkshopbookingsystem.workshop;

import org.example.campusworkshopbookingsystem.booking.BookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class WorkshopService {
    private final WorkshopRepository workshopRepository;
    private final BookingRepository bookingRepository;
    private final Clock clock;

    public WorkshopService(WorkshopRepository repository, BookingRepository bookingRepository, Clock clock) {

        this.workshopRepository = repository;
        this.bookingRepository = bookingRepository;
        this.clock = clock;
    }

//    phase two started

//    students
    public List<String> findUpcomingCategories(List<WorkshopViewModel> workshops) {
        return workshops.stream()
            .map(WorkshopViewModel::getCategory)
            .distinct()
            .toList();
    }

    public List<String> findUpcomingPresenters(List<WorkshopViewModel> workshops) {
        return workshops.stream()
            .map(WorkshopViewModel::getPresenter)
            .distinct()
            .toList();
    }

    public WorkshopDetail getDetail(Long workshopId, Long studentId) {
        WorkshopViewModel summary = getViewModel(workshopId);
        boolean booked = bookingRepository.existsByStudentIdAndWorkshopId(studentId, workshopId);
        return new WorkshopDetail(summary, booked);
    }

    public WorkshopViewModel getViewModel(Long workshopId) {
        Workshop workshop = findWorkshop(workshopId);
        return new WorkshopViewModel(workshop, bookingRepository.countByWorkshopId(workshopId), now());
    }

    public List<WorkshopViewModel> findAllUpcoming(WorkshopFilter filter) {
        LocalDateTime now = now();
        String category = WorkshopFilter.clean(filter.getCategory());
        String title = WorkshopFilter.clean(filter.getTitle());
        String presenter = WorkshopFilter.clean(filter.getPresenter());

        List<Workshop> workshops = (category == null && title == null && presenter == null)
                ? workshopRepository.findAllByStartTimeIsAfterOrderByStartTimeAsc(now)
                : workshopRepository.findByCategoryIgnoreCaseOrPresenterIgnoreCaseOrTitleContainingIgnoreCaseAndStartTimeIsAfterOrderByStartTimeAsc(
                WorkshopFilter.clean(filter.getCategory()),
                WorkshopFilter.clean(filter.getPresenter()),
                WorkshopFilter.clean(filter.getTitle()),
                now);
        return toWorkshopViewModels(workshops, now);
    }


    // ----- Administrator -----

    /** All workshops, past and upcoming, earliest start first. */
    public List<WorkshopViewModel> findAllForAdmin() {
        return toWorkshopViewModels(workshopRepository.findAllByOrderByStartTimeAscIdAsc(), now());
    }

    public WorkshopForm getForm(Long workshopId) {
        return WorkshopForm.from(findWorkshop(workshopId));
    }

    public boolean isInFuture(LocalDateTime startTime) {
        return startTime != null && startTime.isAfter(now());
    }

    @Transactional
    public Workshop create(WorkshopForm form) {
        if (!isInFuture(form.getStartTime())) {
            throw new WorkshopRuleException("startTime", "A new workshop must start in the future.");
        }
        Workshop workshop = new Workshop(
                form.getTitle().trim(),
                form.getCategory().trim(),
                form.getPresenter().trim(),
                form.getDurationMinutes(),
                form.getCapacity(),
                form.getStartTime());
        return workshopRepository.save(workshop);
    }

    /** Updates the existing row, so the workshop keeps its ID. */
    @Transactional
    public Workshop update(Long workshopId, WorkshopForm form) {
        Workshop workshop = findWorkshop(workshopId);
        long bookingCount = bookingRepository.countByWorkshopId(workshopId);
        if (form.getCapacity() < bookingCount) {
            throw new WorkshopRuleException("capacity",
                    "Capacity cannot be lower than the current booking count (" + bookingCount + ").");
        }
        workshop.changeDetails(
                form.getTitle().trim(),
                form.getCategory().trim(),
                form.getPresenter().trim(),
                form.getDurationMinutes(),
                form.getCapacity(),
                form.getStartTime());
        return workshop;
    }

    /** Deletes the workshop only when nobody has booked it. Returns the deleted title. */
    @Transactional
    public String delete(Long workshopId) {
        Workshop workshop = findWorkshop(workshopId);
        long bookingCount = bookingRepository.countByWorkshopId(workshopId);
        if (bookingCount > 0) {
            throw new WorkshopRuleException(null, "\"" + workshop.getTitle() + "\" was not deleted because it has "
                    + bookingCount + (bookingCount == 1 ? " booking." : " bookings."));
        }
        workshopRepository.delete(workshop);
        return workshop.getTitle();
    }


//    helper methods
    private List<WorkshopViewModel> toWorkshopViewModels(List<Workshop> workshops, LocalDateTime now) {
        return workshops.stream()
                .map(w -> new WorkshopViewModel(w, bookingRepository.countByWorkshopId(w.getId()), now))
                .toList();
    }

    private Workshop findWorkshop(Long workshopId) {
        return workshopRepository.findById(workshopId)
                .orElseThrow(() -> new WorkshopNotFoundException(workshopId));
    }

    private LocalDateTime now() {
        return LocalDateTime.now(clock);
    }
}
