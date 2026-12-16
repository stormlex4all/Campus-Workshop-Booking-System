package org.example.campusworkshopbookingsystem.booking;

import jakarta.persistence.*;
import org.example.campusworkshopbookingsystem.user.AppUser;
import org.example.campusworkshopbookingsystem.workshop.Workshop;

import java.time.LocalDateTime;

@Entity
@Table(name = "booking")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private AppUser student;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "workshop_id", nullable = false)
    private Workshop workshop;

    @Column(name = "booked_at", nullable = false)
    private LocalDateTime bookedAt;

    protected Booking() {}

    public Booking(AppUser student, Workshop workshop, LocalDateTime bookedAt) {
        this.student = student;
        this.workshop = workshop;
        this.bookedAt = bookedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public AppUser getStudent() {
        return student;
    }

    public Workshop getWorkshop() {
        return workshop;
    }

    public LocalDateTime getBookedAt() {
        return bookedAt;
    }
}
