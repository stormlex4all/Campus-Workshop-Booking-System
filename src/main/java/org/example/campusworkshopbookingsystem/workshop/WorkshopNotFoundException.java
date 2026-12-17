package org.example.campusworkshopbookingsystem.workshop;

/** Thrown when a workshop ID does not exist. Rendered as the custom 404 page. */
public class WorkshopNotFoundException extends RuntimeException {

    public WorkshopNotFoundException(Long id) {
        super("Workshop " + id + " was not found.");
    }
}
