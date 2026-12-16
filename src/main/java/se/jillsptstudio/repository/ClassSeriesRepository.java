package se.jillsptstudio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.jillsptstudio.entity.ClassSeries;

import java.time.LocalDateTime;
import java.util.List;

public interface ClassSeriesRepository extends JpaRepository<ClassSeries, Long> {

// Hämtar kurser/pass som har minst ett publicerat pass från det valda datmuet och framåt.

    @Query("""
        SELECT course FROM ClassSeries course
        WHERE EXISTS (
        SELECT pass.id FROM ClassSession  pass
        WHERE pass.classSeries = course
        AND pass.published = true AND pass.startTime >= :from
        )
        ORDER BY course.name
""")
    List<ClassSeries> findUpcomingCourses(@Param("from")LocalDateTime from);
}
