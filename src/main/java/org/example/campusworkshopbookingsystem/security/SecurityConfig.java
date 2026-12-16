package org.example.campusworkshopbookingsystem.security;

import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Access rules:
 *   /, /signup, static resources -> public (Spring Security serves its built-in /login page)
 *   /workshops/**, /bookings/** -> STUDENT
 *   /admin/** -> ADMIN (a signed-in student gets the custom 403 page)
 * Logged-out visitors to protected pages are redirected to /login. CSRF stays enabled (default).
 * Users are loaded by {@link AppUserDetailsService}; passwords are checked with BCrypt.
 */
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, RoleBasedSuccessHandler successHandler)
            throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // internal forwards/error dispatches (custom 403 and 404 pages)
                        .dispatcherTypeMatchers(DispatcherType.FORWARD, DispatcherType.ERROR).permitAll()
                        .requestMatchers("/", "/signup", "/access-denied", "/error",
                                "/css/**", "/images/**", "/favicon.ico").permitAll()
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/workshops", "/workshops/**", "/bookings", "/bookings/**").hasRole("STUDENT")
                        .anyRequest().authenticated())

                // Built-in Spring Security login page at /login (no custom template was used).
                // Users type their email in the "Username" field.
                .formLogin(form -> form
                        .successHandler(successHandler)
                        .permitAll())

                // POST /logout; the default success URL /login?logout shows the built-in
                // "You have been signed out" message.
                .logout(LogoutConfigurer::permitAll)
                .exceptionHandling(ex -> ex.accessDeniedPage("/access-denied"));

        return http.build();
    }
}
