package se.jillsptstudio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.jillsptstudio.entity.ClassSession;
import se.jillsptstudio.entity.UserProfile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Hittar kundens profil med hjälp av användarens Keycloak-id.
 * Söker efter profiler på namn.
 * Hämtar kundens sparade pass, med möjlighet att bara visa kommande pass.
 */

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {


    Optional<UserProfile> findByKeycloakId(String keycloakId);


@Query("""
    SELECT profile FROM UserProfile profile
    WHERE LOWER(profile.displayName) Like :search
    ORDER BY profile.displayName
    """)
List<UserProfile> findProfiles(@Param("search") String search);


@Query("""
    SELECT pass FROM UserProfile profile
    JOIN profile.savedSessions pass
    WHERE profile.id = :userId AND pass.published = true
    ORDER BY pass.startTime
    """)
List<ClassSession> findSavedSessions(@Param("userId") Long userId);


@Query("""
    SELECT pass FROM UserProfile profile
    JOIN profile.savedSessions pass
    WHERE profile.id = :userId AND pass.published = true
    AND pass.startTime >= :now
    ORDER BY pass.startTime
    """)
List<ClassSession> findUpcomingSavedSessions(
        @Param("userID") Long userID,
        @Param("now")LocalDateTime now);
}
