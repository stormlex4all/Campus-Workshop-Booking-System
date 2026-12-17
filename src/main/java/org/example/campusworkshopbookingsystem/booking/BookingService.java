package org.example.campusworkshopbookingsystem.booking;

import org.example.campusworkshopbookingsystem.user.AppUser;
import org.example.campusworkshopbookingsystem.user.AppUserRepository;
import org.example.campusworkshopbookingsystem.workshop.Workshop;
import org.example.campusworkshopbookingsystem.workshop.WorkshopNotFoundException;
import org.example.campusworkshopbookingsystem.workshop.WorkshopRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Booking rules. These checks run here, in the service, even when a page hides the button,
 * so a hand-typed POST is refused in exactly the same way.
 */
@Service
@Transactional(readOnly = true)
public class BookingService {

    public static final String MSG_STARTED = "Registration is closed. This workshop has already started.";
    public static final String MSG_DUPLICATE = "You have already booked this workshop.";
    public static final String MSG_FULL = "This workshop is full.";
    public static final String MSG_NOT_YOURS = "That booking was not found in your account.";
    public static final String MSG_CANCEL_STARTED = "This booking can no longer be cancelled because the workshop has already started.";

    private final BookingRepository bookingRepository;
    private final WorkshopRepository workshopRepository;
    private final AppUserRepository userRepository;
    private final Clock clock;

    public BookingService(BookingRepository bookingRepository, WorkshopRepository workshopRepository,
                          AppUserRepository userRepository, Clock clock) {
        this.bookingRepository = bookingRepository;
        this.workshopRepository = workshopRepository;
        this.userRepository = userRepository;
        this.clock = clock;
    }

    /**
     * Books one seat for the student. Checks, in order: workshop exists (404), not started,
     * not already booked, a seat is left. Any refusal saves nothing. Returns the workshop title.
     */
    @Transactional
    public String book(Long workshopId, Long studentId) {
        Workshop workshop = workshopRepository.findById(workshopId)
                .orElseThrow(() -> new WorkshopNotFoundException(workshopId));
        LocalDateTime now = LocalDateTime.now(clock);

        if (workshop.hasStartedAt(now)) {
            throw new BookingRefusedException(MSG_STARTED);
        }
        if (bookingRepository.existsByStudentIdAndWorkshopId(studentId, workshopId)) {
            throw new BookingRefusedException(MSG_DUPLICATE);
        }
        long seatsLeft = workshop.getCapacity() - bookingRepository.countByWorkshopId(workshopId);
        if (seatsLeft <= 0) {
            throw new BookingRefusedException(MSG_FULL);
        }

        AppUser student = userRepository.getReferenceById(studentId);
        bookingRepository.save(new Booking(student, workshop, now));
        return workshop.getTitle();
    }

    /**
     * Cancels the student's own booking before the workshop starts. The booking is looked up by
     * its ID AND the authenticated student's ID, so another student's booking is never found.
     * Deleting the row restores the seat. Returns the workshop title.
     */
    @Transactional
    public String cancel(Long bookingId, Long studentId) {
        Booking booking = bookingRepository.findByIdAndStudentId(bookingId, studentId)
                .orElseThrow(() -> new BookingRefusedException(MSG_NOT_YOURS));
        if (booking.getWorkshop().hasStartedAt(LocalDateTime.now(clock))) {
            throw new BookingRefusedException(MSG_CANCEL_STARTED);
        }
        String title = booking.getWorkshop().getTitle();
        bookingRepository.delete(booking);
        return title;
    }

    /** The signed-in student's bookings, earliest workshop start first. */
    public List<BookingView> findForStudent(Long studentId) {
        LocalDateTime now = LocalDateTime.now(clock);
        return bookingRepository.findByStudentIdOrderByWorkshopStartTimeAsc(studentId).stream()
                .map(b -> new BookingView(b, now))
                .toList();
    }

//    /** Students registered for one workshop, earliest booking first. */
//    public List<RegistrationView> findRegistrations(Long workshopId) {
//        if (!workshopRepository.existsById(workshopId)) {
//            throw new WorkshopNotFoundException(workshopId);
//        }
//        return bookingRepository.findRegistrations(workshopId).stream()
//                .map(RegistrationView::new)
//                .toList();
//    }

    /**
     * Administrator removal (team-of-three). Allowed at any time, including after the
     * workshop has started. Returns details for the confirmation message and redirect.
     */
//    @Transactional
//    public RemovedRegistration removeAsAdmin(Long bookingId) {
//        Booking booking = bookingRepository.findById(bookingId)
//                .orElseThrow(() -> new BookingRefusedException("That registration no longer exists."));
//        RemovedRegistration removed = new RemovedRegistration(
//                booking.getWorkshop().getId(),
//                booking.getWorkshop().getTitle(),
//                booking.getStudent().getFullName());
//        bookingRepository.delete(booking);
//        return removed;
//    }
//
//    public record RemovedRegistration(Long workshopId, String workshopTitle, String studentName) {}
}
