package se.jillsptstudio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.jillsptstudio.entity.CoachProfile;
import se.jillsptstudio.enums.CoachApprovalStatus;

import java.util.List;
import java.util.Optional;

/**
 * Hämtar coacher som väntar på godkännande eller redan är godkända.
 * Hittar en coachprofil via coachens id eller användarens id.
 */

public interface CoachProfileRepository extends JpaRepository<CoachProfile, Long> {


@Query("""
    SELECT coach FROM CoachProfile  coach
    JOIN coach.userProfile profile
    WHERE coach.approvalStatus = :status
    ORDER BY profile.displayName
    """)
    List<CoachProfile> findCoaches(@Param("status")CoachApprovalStatus status);


@Query("SELECT coach FROM CoachProfile  coach WHERE  coach.id = :id AND coach.approvalStatus =:status")
    Optional<CoachProfile> findCoach(@Param("id") Long id, @Param("status") CoachApprovalStatus status);

@Query("SELECT coach FROM CoachProfile coach WHERE coach.userProfile.id = :userId")
    Optional<CoachProfile> findCoachByUser(@Param("userId") Long userId);
}



