package org.example.campusworkshopbookingsystem.workshop;

/**
 * Thrown by WorkshopService when an administrator action breaks a business rule
 * (Either past start time on creation or capacity below booking count or delete with bookings).
 * {@code field} names the form field the error belongs beside, or is null for a page-level message.
 */
public class WorkshopRuleException extends RuntimeException {

    private final String field;

    public WorkshopRuleException(String field, String message) {
        super(message);
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
