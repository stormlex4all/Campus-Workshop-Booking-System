package org.example.campusworkshopbookingsystem.booking;

import java.time.LocalDateTime;

/** One row on the student's "My bookings" page. */
public class BookingView {

    private final Long id;
    private final Long workshopId;
    private final String workshopTitle;
    private final LocalDateTime workshopStartTime;
    private final LocalDateTime bookedAt;
    private final boolean cancellable;

    public BookingView(Booking booking, LocalDateTime now) {
        this.id = booking.getId();
        this.workshopId = booking.getWorkshop().getId();
        this.workshopTitle = booking.getWorkshop().getTitle();
        this.workshopStartTime = booking.getWorkshop().getStartTime();
        this.bookedAt = booking.getBookedAt();
        this.cancellable = !booking.getWorkshop().hasStartedAt(now);
    }

    public Long getId() {
        return id;
    }

    public Long getWorkshopId() {
        return workshopId;
    }

    public String getWorkshopTitle() {
        return workshopTitle;
    }

    public LocalDateTime getWorkshopStartTime() {
        return workshopStartTime;
    }

    public LocalDateTime getBookedAt() {
        return bookedAt;
    }

    public boolean isCancellable() {
        return cancellable;
    }
}
