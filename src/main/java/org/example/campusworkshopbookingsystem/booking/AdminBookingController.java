package org.example.campusworkshopbookingsystem.booking;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** For a team-of-three: an administrator removes a registration (allowed even after the start time). */
@Controller
public class AdminBookingController {

    private final BookingService bookingService;

    public AdminBookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/admin/bookings/{id}/remove")
    public String remove(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            BookingService.RemovedRegistration removed = bookingService.removeAsAdmin(id);
            redirectAttributes.addFlashAttribute("successMessage",
                    removed.studentName() + " was removed from \"" + removed.workshopTitle() + "\".");
            return "redirect:/admin/workshops/" + removed.workshopId() + "/registrations";
        } catch (BookingRefusedException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:/admin/workshops";
        }
    }
}
