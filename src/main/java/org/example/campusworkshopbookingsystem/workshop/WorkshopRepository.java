package org.example.campusworkshopbookingsystem.workshop;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface WorkshopRepository extends JpaRepository<Workshop, Long> {
    List<Workshop> findAllByStartTimeIsAfterOrderByStartTimeAsc(LocalDateTime now);

    List<Workshop> findByCategoryIgnoreCaseOrderByStartTimeAsc(String category);

    List<Workshop> findByPresenterIgnoreCaseOrderByStartTimeAsc(String presenter);

    List<Workshop> findByCategoryIgnoreCaseOrPresenterIgnoreCaseOrTitleContainingIgnoreCaseAndStartTimeIsAfterOrderByStartTimeAsc(
            String category,
            String presenter,
            String title,
            LocalDateTime now);

    @Query("select distinct w.category from Workshop w where w.startTime > :now order by w.category")
    List<String> findUpcomingCategories(@Param("now") LocalDateTime now);

    @Query("select distinct w.presenter from Workshop w where w.startTime > :now order by w.presenter")
    List<String> findUpcomingPresenters(@Param("now") LocalDateTime now);
}
