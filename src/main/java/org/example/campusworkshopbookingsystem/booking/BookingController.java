package org.example.campusworkshopbookingsystem.booking;

import org.example.campusworkshopbookingsystem.security.AppUserPrincipal;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Student booking actions. The student ID always comes from the authenticated principal. */
@Controller
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/workshops/{id}/book")
    public String book(@PathVariable Long id, @AuthenticationPrincipal AppUserPrincipal principal,
                       RedirectAttributes redirectAttributes) {
        try {
            String title = bookingService.book(id, principal.getId());
            redirectAttributes.addFlashAttribute("successMessage", "Your seat in \"" + title + "\" is booked.");
            return "redirect:/bookings";
        } catch (BookingRefusedException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:/workshops/" + id;
        }
    }

    @GetMapping("/bookings")
    public String myBookings(@AuthenticationPrincipal AppUserPrincipal principal, Model model) {
        model.addAttribute("bookings", bookingService.findForStudent(principal.getId()));
        return "student/bookings/list";
    }

    @PostMapping("/bookings/{id}/cancel")
    public String cancel(@PathVariable Long id, @AuthenticationPrincipal AppUserPrincipal principal,
                         RedirectAttributes redirectAttributes) {
        try {
            String title = bookingService.cancel(id, principal.getId());
            redirectAttributes.addFlashAttribute("successMessage",
                    "Your booking for \"" + title + "\" was cancelled and the seat has been released.");
        } catch (BookingRefusedException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/bookings";
    }
}
