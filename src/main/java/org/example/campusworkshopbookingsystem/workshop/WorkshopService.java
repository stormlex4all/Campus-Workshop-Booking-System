package org.example.campusworkshopbookingsystem.workshop;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static java.time.LocalDateTime.now;

@Service
@Transactional(readOnly = true)
public class WorkshopService {
    private final WorkshopRepository workshopRepository;
//    private final BookingRepository bookingRepository;

    public WorkshopService(WorkshopRepository repository) {

        this.workshopRepository = repository;
//        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public WorkshopResponse add(WorkshopRequest request) {
        Workshop workshop = new Workshop(
                request.title(),
                request.category(),
                request.presenter(),
                request.durationMinutes(),
                request.capacity());
        throw new RuntimeException("Not implemented");

//        return WorkshopResponse.fromWorkshop(repository.save(workshop));
    }

    @Transactional
    public Optional<WorkshopResponse> update(Long id, WorkshopRequest request) {
        return workshopRepository.findById(id)
            .map(existing -> {
                existing.changeDetails(
                        request.title(),
                        request.category(),
                        request.presenter(),
                        request.durationMinutes(),
                        request.capacity());

                return WorkshopResponse.fromWorkshop(existing);
        });
    }

    @Transactional
    public boolean delete(Long id) {
        if (!workshopRepository.existsById(id)) {
            return false;
        }
        workshopRepository.deleteById(id);
        return true;
    }

//    phase two started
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

    private List<WorkshopViewModel> toWorkshopViewModels(List<Workshop> workshops, LocalDateTime now) {
        return workshops.stream()
                .map(w -> new WorkshopViewModel(w, 0L, now))
                .toList();
    }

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

//    public WorkshopDetail getDetail(Long workshopId, Long studentId) {
//        WorkshopSummary summary = getSummary(workshopId);
//        boolean booked = bookingRepository.existsByStudentIdAndWorkshopId(studentId, workshopId);
//        return new WorkshopDetail(summary, booked);
//    }
}
