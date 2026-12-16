package se.jillsptstudio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.jillsptstudio.entity.ClassSession;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Hämtar publicerade pass till veckoschemat.
 * träningsform eller coach och filtrera på träningsform, coach och nivå.
 * Hämtar också passdetaljer, nivåer och alla publicerade tillfällen i en kurs.
 * För personalen hämtar den studions och coachens veckoschema.
 * Den kan även hitta pass som överlappar en vald tid i ett rum.
 */

public interface ClassSessionRepository extends JpaRepository<ClassSession, Long> {


    @Query("""
            SELECT pass FROM ClassSession pass
            JOIN pass.classType training
            LEFT JOIN pass.coachProfile coach
            LEFT JOIN coach.userProfile profile
            WHERE pass.published = true
              AND pass.startTime >= :from AND pass.startTime < :to
              AND (:typeId IS NULL OR training.id = :typeId)
              AND (:coachId IS NULL OR coach.id = :coachId)
              AND (:level IS NULL OR LOWER(pass.level) = LOWER(:level))
              AND (:search IS NULL
                   OR LOWER(training.name) LIKE :search
                   OR LOWER(profile.displayName) LIKE :search)
            ORDER BY pass.startTime
            """)
    List<ClassSession> findWeekSessions(
            @Param("from")LocalDateTime from,
            @Param("to") LocalDateTime to,
            @Param("typeId") Long typeId,
            @Param("coachId") Long coachId,
            @Param("level") String level,
            @Param("search") String search);


    @Query("SELECT pass FROM ClassSession  pass WHERE pass.id = :id AND pass.published = true")
    Optional<ClassSession> findSession(@Param("id")Long id);

    @Query("""
            SELECT DISTINCT pass.level FROM ClassSession pass
            WHERE pass.published = true AND pass.level IS NOT NULL AND TRIM(pass.level) <> ''
              AND pass.startTime >= :from AND pass.startTime < :to
            ORDER BY pass.level
            """)
    List<String> findLevels(@Param("from") LocalDateTime from, @Param("to") LocalDateTime to);

    @Query("""
            SELECT pass FROM ClassSession pass
            WHERE pass.classSeries.id = :seriesId AND pass.published = true
            ORDER BY pass.startTime
            """)
    List<ClassSession> findCourseSessions(@Param("seriesId") Long seriesId);

    @Query("""
            SELECT pass FROM ClassSession pass
            WHERE pass.startTime >= :from AND pass.startTime < :to
            ORDER BY pass.startTime
            """)
    List<ClassSession> findStudioWeek(@Param("from") LocalDateTime from, @Param("to") LocalDateTime to);

    @Query("""
            SELECT pass FROM ClassSession pass
            WHERE pass.startTime >= :from AND pass.startTime < :to
              AND pass.coachProfile.id = :coachId
            ORDER BY pass.startTime
            """)
    List<ClassSession> findCoachWeek(
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to,
            @Param("coachId") Long coachId);

    @Query("""
            SELECT pass FROM ClassSession pass
            WHERE pass.room.id = :roomId
              AND pass.startTime < :to AND pass.endTime > :from
            ORDER BY pass.startTime
            """)
    List<ClassSession> findRoomSessions(
            @Param("roomId") Long roomId,
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to);
}
