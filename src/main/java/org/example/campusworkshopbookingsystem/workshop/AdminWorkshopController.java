package org.example.campusworkshopbookingsystem.workshop;

import jakarta.validation.Valid;
import org.example.campusworkshopbookingsystem.booking.BookingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/** Administrator pages: list, create, edit, delete, and registrations. */
@Controller
@RequestMapping("/admin/workshops")
public class AdminWorkshopController {

    private final WorkshopService workshopService;
    private final BookingService bookingService;

    public AdminWorkshopController(WorkshopService workshopService, BookingService bookingService) {
        this.workshopService = workshopService;
        this.bookingService = bookingService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("workshops", workshopService.findAllForAdmin());
        return "admin/workshops/list";
    }

    // ----- Create -----

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("workshopForm", new WorkshopForm());
        addCreateMode(model);
        return "admin/workshops/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("workshopForm") WorkshopForm form, BindingResult bindingResult,
                         Model model, RedirectAttributes redirectAttributes) {
        if (form.getStartTime() != null && !workshopService.isInFuture(form.getStartTime())) {
            bindingResult.rejectValue("startTime", "past", "A new workshop must start in the future.");
        }
        if (bindingResult.hasErrors()) {
            addCreateMode(model);
            return "admin/workshops/form";
        }
        try {
            Workshop created = workshopService.create(form);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Workshop \"" + created.getTitle() + "\" was created.");
            return "redirect:/admin/workshops";
        } catch (WorkshopRuleException ex) {
            rejectRule(bindingResult, ex);
            addCreateMode(model);
            return "admin/workshops/form";
        }
    }

    // ----- Edit -----

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("workshopForm", workshopService.getForm(id));
        addEditMode(model, id);
        return "admin/workshops/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("workshopForm") WorkshopForm form,
                         BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            addEditMode(model, id);
            return "admin/workshops/form";
        }
        try {
            Workshop updated = workshopService.update(id, form);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Workshop \"" + updated.getTitle() + "\" (ID " + updated.getId() + ") was updated.");
            return "redirect:/admin/workshops";
        } catch (WorkshopRuleException ex) {
            rejectRule(bindingResult, ex);
            addEditMode(model, id);
            return "admin/workshops/form";
        }
    }

    // ----- Delete -----

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            String title = workshopService.delete(id);
            redirectAttributes.addFlashAttribute("successMessage", "Workshop \"" + title + "\" was deleted.");
        } catch (WorkshopRuleException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/admin/workshops";
    }

    // ----- Registrations -----

    @GetMapping("/{id}/registrations")
    public String registrations(@PathVariable Long id, Model model) {
        model.addAttribute("workshop", workshopService.getViewModel(id));
        model.addAttribute("registrations", bookingService.findRegistrations(id));
        return "admin/workshops/registrations";
    }

    // ----- Helpers: one shared form template, different heading/button/action -----

    private void addCreateMode(Model model) {
        model.addAttribute("formHeading", "New workshop");
        model.addAttribute("submitLabel", "Create workshop");
        model.addAttribute("formAction", "/admin/workshops");
        model.addAttribute("editing", false);
    }

    private void addEditMode(Model model, Long id) {
        model.addAttribute("formHeading", "Edit workshop");
        model.addAttribute("submitLabel", "Save changes");
        model.addAttribute("formAction", "/admin/workshops/" + id);
        model.addAttribute("editing", true);
        model.addAttribute("workshopId", id);
    }

    private void rejectRule(BindingResult bindingResult, WorkshopRuleException ex) {
        if (ex.getField() != null) {
            bindingResult.rejectValue(ex.getField(), "rule", ex.getMessage());
        } else {
            bindingResult.reject("rule", ex.getMessage());
        }
    }
}
