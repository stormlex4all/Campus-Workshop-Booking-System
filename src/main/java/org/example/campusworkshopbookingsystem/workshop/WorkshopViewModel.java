package org.example.campusworkshopbookingsystem.workshop;

import java.time.LocalDateTime;

public class WorkshopViewModel {
    private final Long id;
    private final String title;
    private final String category;
    private final String presenter;
    private final Integer durationMinutes;
    private final LocalDateTime startTime;
    private final Integer capacity;
    private final long bookingCount;
    private final boolean started;

    public WorkshopViewModel(Workshop workshop, long bookingCount, LocalDateTime now) {
        this.id = workshop.getId();
        this.title = workshop.getTitle();
        this.category = workshop.getCategory();
        this.presenter = workshop.getPresenter();
        this.durationMinutes = workshop.getDurationMinutes();
        this.startTime = workshop.getStartTime();
        this.capacity = workshop.getCapacity();
        this.bookingCount = bookingCount;
        this.started = workshop.hasStartedAt(now);
    }

    public long getSeatsLeft() {
        return Math.max(0, capacity - bookingCount);
    }

    public boolean isFull() {
        return getSeatsLeft() <= 0;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getPresenter() {
        return presenter;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public long getBookingCount() {
        return bookingCount;
    }

    public boolean isStarted() {
        return started;
    }
}
