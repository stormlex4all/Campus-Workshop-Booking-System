package org.example.campusworkshopbookingsystem.workshop;

/** View model for GET /workshops/{id}: the workshop plus what the current student can do. */
public class WorkshopDetail {

    private final WorkshopViewModel workshop;
    private final BookingAvailability availability;

    public WorkshopDetail(WorkshopViewModel workshop, boolean bookedByStudent) {
        this.workshop = workshop;
        if (workshop.isStarted()) {
            this.availability = BookingAvailability.REGISTRATION_CLOSED;
        } else if (bookedByStudent) {
            this.availability = BookingAvailability.ALREADY_BOOKED;
        } else if (workshop.isFull()) {
            this.availability = BookingAvailability.FULL;
        } else {
            this.availability = BookingAvailability.OPEN;
        }
    }

    public WorkshopViewModel getWorkshop() {
        return workshop;
    }

    public BookingAvailability getAvailability() {
        return availability;
    }

    public String getAvailabilityName() {
        return availability.name();
    }
}
