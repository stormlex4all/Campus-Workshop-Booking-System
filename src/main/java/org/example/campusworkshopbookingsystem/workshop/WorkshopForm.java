package org.example.campusworkshopbookingsystem.workshop;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

/**
 * Shared form object for "New workshop" and "Edit workshop" (replaced the Phase 1 WorkshopRequest record).
 * A mutable class so Thymeleaf th:field can bind to it and keep entered values after a failed submit.
 */
public class WorkshopForm {

        @NotBlank(message = "Title is required.")
        @Size(max = 100, message = "Title must be at most {max} characters.")
        private String title;

        @NotBlank(message = "Category is required.")
        @Size(max = 40, message = "Category must be at most {max} characters.")
        private String category;

        @NotBlank(message = "Presenter is required.")
        @Size(max = 100, message = "Presenter must be at most {max} characters.")
        private String presenter;

        @NotNull(message = "Duration is required.")
        @Min(value = 15, message = "Duration must be between 15 and 480 minutes.")
        @Max(value = 480, message = "Duration must be between 15 and 480 minutes.")
        private Integer durationMinutes;

        @NotNull(message = "Capacity is required.")
        @Min(value = 1, message = "Capacity must be between 1 and 500.")
        @Max(value = 500, message = "Capacity must be between 1 and 500.")
        private Integer capacity;

        // Matches the value format of an <input type="datetime-local">, e.g. 2027-05-12T10:00
        @NotNull(message = "Start time is required.")
        @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
        private LocalDateTime startTime;

        public WorkshopForm() {}

        public static WorkshopForm from(Workshop workshop) {
                WorkshopForm form = new WorkshopForm();
                form.setTitle(workshop.getTitle());
                form.setCategory(workshop.getCategory());
                form.setPresenter(workshop.getPresenter());
                form.setDurationMinutes(workshop.getDurationMinutes());
                form.setCapacity(workshop.getCapacity());
                form.setStartTime(workshop.getStartTime());
                return form;
        }

        public String getTitle() {
                return title;
        }

        public void setTitle(String title) {
                this.title = title;
        }

        public String getCategory() {
                return category;
        }

        public void setCategory(String category) {
                this.category = category;
        }

        public String getPresenter() {
                return presenter;
        }

        public void setPresenter(String presenter) {
                this.presenter = presenter;
        }

        public Integer getDurationMinutes() {
                return durationMinutes;
        }

        public void setDurationMinutes(Integer durationMinutes) {
                this.durationMinutes = durationMinutes;
        }

        public Integer getCapacity() {
                return capacity;
        }

        public void setCapacity(Integer capacity) {
                this.capacity = capacity;
        }

        public LocalDateTime getStartTime() {
                return startTime;
        }

        public void setStartTime(LocalDateTime startTime) {
                this.startTime = startTime;
        }
}
