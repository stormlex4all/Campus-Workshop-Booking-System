package org.example.campusworkshopbookingsystem.web;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

/**
 * Services read "now" from this clock instead of calling LocalDateTime.now() directly,
 * so unit tests we added can fix the time and check the start-time rules exactly.
 */
@Configuration
public class ClockConfig {

    @Bean
    public Clock clock() {
        return Clock.systemDefaultZone();
    }
}
