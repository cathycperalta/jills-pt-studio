package se.jillsptstudio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.jillsptstudio.entity.RoomBooking;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Hämtar reservationer som tar upp hela eller delar av tiden du söker på.
 * Väljer du ett rum visas bara det rummet. Annars visas alla rum.
 */

public interface RoomBookingRepository extends JpaRepository<RoomBooking, Long> {

@Query("""
    SELECT booking FROM RoomBooking  booking
    WHERE booking.startTime < :to AND booking.endTime > :from
    AND (:roomId IS NULL OR booking.room.id = :roomId)
    ORDER BY booking.startTime
    """)
    List<RoomBooking> findRoomBookings(
        @Param("roomId") Long roomId,
        @Param("from")LocalDateTime from,
        @Param("to") LocalDateTime to);
}
