package org.example.campusworkshopbookingsystem.booking;

/** A booking or cancellation that a business rule refused. The message is shown to the user. */
public class BookingRefusedException extends RuntimeException {

    public BookingRefusedException(String message) {
        super(message);
    }
}
