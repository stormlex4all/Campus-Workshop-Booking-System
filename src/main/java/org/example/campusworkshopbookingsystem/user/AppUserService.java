package org.example.campusworkshopbookingsystem.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
@Transactional(readOnly = true)
public class AppUserService {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AppUserService(AppUserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Registers a new STUDENT. Duplicate emails are refused ignoring capitalization
     * (the UNIQUE constraint on app_user.email also backs this up). The password is stored as a BCrypt hash.
     */
    @Transactional
    public AppUser registerStudent(SignupForm form) {
        String email = form.getEmail().trim().toLowerCase(Locale.ROOT);
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new DuplicateEmailException(email);
        }
        AppUser student = new AppUser(
                form.getFullName().trim(),
                email,
                passwordEncoder.encode(form.getPassword()),
                Role.STUDENT);
        return userRepository.save(student);
    }
}
