package org.example.campusworkshopbookingsystem.booking;

import java.time.LocalDateTime;

/** View for one registered student on the administrator's registrations page. */
public class RegistrationView {

    private final Long bookingId;
    private final String studentName;
    private final String studentEmail;
    private final LocalDateTime bookedAt;

    public RegistrationView(Booking booking) {
        this.bookingId = booking.getId();
        this.studentName = booking.getStudent().getFullName();
        this.studentEmail = booking.getStudent().getEmail();
        this.bookedAt = booking.getBookedAt();
    }

    public Long getBookingId() {
        return bookingId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public LocalDateTime getBookedAt() {
        return bookedAt;
    }
}
