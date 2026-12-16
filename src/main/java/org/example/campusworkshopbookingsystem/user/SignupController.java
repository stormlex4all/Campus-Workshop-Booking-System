package org.example.campusworkshopbookingsystem.user;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class SignupController {

    private final AppUserService userService;

    public SignupController(AppUserService userService) {
        this.userService = userService;
    }

    @GetMapping("/signup")
    public String showForm(@ModelAttribute("signupForm") SignupForm form) {
        return "public/auth/signup";
    }

    @PostMapping("/signup")
    public String register(@Valid @ModelAttribute("signupForm") SignupForm form,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes) {
        boolean passwordsEntered = form.getPassword() != null && form.getConfirmPassword() != null
                && !form.getConfirmPassword().isBlank();
        if (passwordsEntered && !form.getPassword().equals(form.getConfirmPassword())) {
            bindingResult.rejectValue("confirmPassword", "mismatch", "Passwords do not match.");
        }

        if (!bindingResult.hasErrors()) {
            try {
                AppUser student = userService.registerStudent(form);
                redirectAttributes.addFlashAttribute("registeredEmail", student.getEmail());
                return "redirect:/signup";
            } catch (DuplicateEmailException ex) {
                bindingResult.rejectValue("email", "duplicate", "An account with this email already exists.");
            }
        }

        // Keep the name and email; clear the password fields.
        form.setPassword("");
        form.setConfirmPassword("");
        return "public/auth/signup";
    }
}
