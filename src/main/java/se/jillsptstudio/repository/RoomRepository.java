package se.jillsptstudio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import se.jillsptstudio.entity.Room;
import java.util.Optional;

import java.util.List;

/**
 * Hämtar alla rum i namnordning och hittar ett rum via id eller namn.
 */

public interface RoomRepository extends JpaRepository<Room, Long> {

    @Query("SELECT room FROM Room room ORDER BY room.name")
    List<Room> findRooms();

    Optional<Room> findByNameIgnoreCase(String name);
}
