package org.example.campusworkshopbookingsystem.workshop;

import org.example.campusworkshopbookingsystem.security.AppUserPrincipal;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/workshops")
public class WorkshopController {

    private final WorkshopService workshopService;

    public WorkshopController(WorkshopService workshopService) {
        this.workshopService = workshopService;
    }

    @GetMapping
    public String list(@ModelAttribute("filter") WorkshopFilter filter, Model model) {
        List<WorkshopViewModel> workshops = workshopService.findAllUpcoming(filter);
        model.addAttribute("workshops", workshops);
        model.addAttribute("categories", workshopService.findUpcomingCategories(workshops));
        model.addAttribute("presenters", workshopService.findUpcomingPresenters(workshops));
        return "student/workshops/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, @AuthenticationPrincipal AppUserPrincipal principal, Model model) {
        model.addAttribute("detail", workshopService.getDetail(id, principal.getId()));
        return "student/workshops/detail";
    }
}
