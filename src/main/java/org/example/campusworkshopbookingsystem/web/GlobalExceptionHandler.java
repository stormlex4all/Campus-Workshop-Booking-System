package org.example.campusworkshopbookingsystem.web;

import org.example.campusworkshopbookingsystem.workshop.WorkshopNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/** Turns "not found" situations into the custom 404 page (error/404.html). */
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(WorkshopNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String workshopNotFound(WorkshopNotFoundException ex, Model model) {
        model.addAttribute("message", ex.getMessage());
        return "errors/404";
    }

    /** e.g. /workshops/abc - an ID that can never exist. */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String badId(Model model) {
        model.addAttribute("message", "The page you requested does not exist.");
        return "errors/404";
    }
}
