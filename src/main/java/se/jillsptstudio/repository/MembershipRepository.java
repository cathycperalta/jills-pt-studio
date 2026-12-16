package se.jillsptstudio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.jillsptstudio.entity.Membership;

import java.time.LocalDate;
import java.util.List;

/**
 * Hämtar kundens medlemskap med det senast startade först.
 * Kan också visa vilka medlemskap som gäller på ett valt datum.
 */
public interface MembershipRepository extends JpaRepository<Membership, Long> {

@Query("SELECT membership FROM Membership membership WHERE membership.userProfile.id = :userId ORDER BY  membership.startDate DESC")
    List<Membership> findMemberships(@Param("userId") Long userId);


@Query("""
      SELECT membership FROM Membership membership
      WHERE membership.userProfile.id = :userId
      AND membership.startDate <= :date
      AND (membership.endDate IS NULL OR membership.endDate >= :date)
      ORDER BY membership.startDate DESC 
      """)
    List<Membership> findValidMemberships(@Param("userId") Long userId, @Param("date")LocalDate date);
}
