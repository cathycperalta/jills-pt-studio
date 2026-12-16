package se.jillsptstudio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.jillsptstudio.entity.TrainingClipCard;

import java.time.LocalDate;
import java.util.List;

/**
 * Hämtar kundens klippkort så att kunden kan se hur många klipp som finns kvar.
 * Hämtar också de kort som har klipp kvar och kan användas på ett valt datum.
 */

public interface TrainingClipCardRepository extends JpaRepository<TrainingClipCard, Long> {

    @Query("SELECT card FROM TrainingClipCard card WHERE card.userProfile.id = :userId  ORDER BY card.startDate DESC")
    List<TrainingClipCard> findClipCards(@Param("userId") Long userId);


    @Query("""
            SELECT card FROM TrainingClipCard card 
            WHERE card.userProfile.id = :userId AND card.remainingClips > 0 
            AND card.startDate <= :date
            AND (card.endDate IS NULL OR card.endDate >= :date)
            ORDER BY card.endDate
            """)
    List<TrainingClipCard> findUsableClipCards(@Param("userId") Long userId, @Param("date")LocalDate date);
}
