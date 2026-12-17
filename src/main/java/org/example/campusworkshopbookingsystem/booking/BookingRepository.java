package org.example.campusworkshopbookingsystem.booking;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    long countByWorkshopId(Long workshopId);

    boolean existsByStudentIdAndWorkshopId(Long studentId, Long workshopId);

    /** Ownership check: finds the booking only if it belongs to this student. */
    Optional<Booking> findByIdAndStudentId(Long id, Long studentId);

    @EntityGraph(attributePaths = "workshop")
    List<Booking> findByStudentIdOrderByWorkshopStartTimeAsc(Long studentId);

    @EntityGraph(attributePaths = "student")
    List<Booking> findByWorkshopIdOrderByBookedAtAsc(Long workshopId);
}
