package org.example.campusworkshopbookingsystem.workshop;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface WorkshopRepository extends JpaRepository<Workshop, Long> {
    List<Workshop> findAllByStartTimeIsAfterOrderByStartTimeAsc(LocalDateTime now);

    List<Workshop> findByCategoryIgnoreCaseOrPresenterIgnoreCaseOrTitleContainingIgnoreCaseAndStartTimeIsAfterOrderByStartTimeAsc(
            String category,
            String presenter,
            String title,
            LocalDateTime now);

    /** Administrator list: every workshop, past and upcoming, earliest start first. */
    List<Workshop> findAllByOrderByStartTimeAscIdAsc();
}
