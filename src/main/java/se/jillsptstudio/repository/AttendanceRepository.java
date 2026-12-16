package se.jillsptstudio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.jillsptstudio.entity.Attendance;
import java.util.Optional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Kollar om närvaro har registrerats för en bokning på ett visst pass.
 * Hämtar all registrerad närvaro för passet.
 * Räknar hur många pass en kund har deltagit i under en vald period.
 */

public interface AttendanceRepository  extends JpaRepository<Attendance, Long> {
    @Query("SELECT attendance FROM Attendance attendance WHERE attendance.booking.id = :bookingId AND attendance.classSession.id = :sessionId")
    Optional<Attendance> findAttendance(
            @Param("bookingId") Long bookingId,
            @Param("sessionId") Long sessionId);

    @Query("SELECT attendance FROM Attendance attendance WHERE attendance.classSession.id = :sessionId")
    List<Attendance> findSessionAttendance(@Param("sessionId") Long sessionId);

    @Query("""
            SELECT COUNT(attendance) FROM Attendance attendance
            JOIN attendance.classSession pass
            WHERE attendance.booking.userProfile.id = :userId
              AND attendance.present = true
              AND pass.startTime >= :from AND pass.startTime < :to
            """)
    long countVisits(
            @Param("userId") Long userId,
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to);
}
