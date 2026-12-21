package se.jillsptstudio.service;


import org.springframework.stereotype.Service;
import se.jillsptstudio.dto.RoomBookingResponse;
import se.jillsptstudio.dto.RoomResponse;
import se.jillsptstudio.entity.ClassSession;
import se.jillsptstudio.entity.Room;
import se.jillsptstudio.repository.ClassSessionRepository;
import se.jillsptstudio.repository.RoomRepository;
import se.jillsptstudio.entity.RoomBooking;
import se.jillsptstudio.repository.RoomBookingRepository;
import java.time.LocalDateTime;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

/**
 * Hämtar rum till rumslistan och till vyn för ett enskilt rum.
 */

@Service
public class RoomService {

    private final RoomRepository rooms;
    private final RoomBookingRepository roomBookings;
    private final ClassSessionRepository sessions;

    public RoomService(RoomRepository rooms, RoomBookingRepository roomBookings, ClassSessionRepository sessions) {
        this.rooms = rooms;
        this.roomBookings = roomBookings;
        this.sessions = sessions;
    }


    public List<Room> getRooms() {
        return rooms.findRooms();
    }

    public Optional<Room> getRoom(Long id) {
        return rooms.findById(id);
    }

    public Optional<Room> getRoomByName(String name) {
        return rooms.findByNameIgnoreCase(name);
    }

    public List<RoomBooking> getRoomBookings(Long roomId, LocalDateTime from, LocalDateTime to) {
        return roomBookings.findRoomBookings(roomId, from, to);
    }

    public List<ClassSession> getRoomSessions(Long roomId, LocalDateTime from, LocalDateTime to) {
        return sessions.findRoomSessions(roomId, from, to);
    }

    public boolean isRoomAvailable(Long roomId, LocalDateTime from, LocalDateTime to) {
        return getRoomSessions(roomId, from, to).isEmpty()
                && getRoomBookings(roomId, from, to).isEmpty();
    }

    @Transactional
    public RoomBooking bookRoom(Long roomId, LocalDateTime from, LocalDateTime to, String reason) {
        Room room = rooms.findById(roomId)
                .orElseThrow(() -> new NoSuchElementException("Rummet finns inte."));

        if (!to.isAfter(from)) {
            throw new IllegalArgumentException("Sluttiden måste vara efter starttiden.");
        }

        if (!isRoomAvailable(roomId, from, to)) {
            throw new IllegalStateException("Rummet är upptaget under den valda tiden.");
        }

        return roomBookings.save(new RoomBooking(room, from, to, reason));
    }

    @Transactional
    public void cancelRoomBooking(Long bookingId) {
        RoomBooking booking = roomBookings.findById(bookingId)
                .orElseThrow(() -> new NoSuchElementException("Rumsreservationen finns inte."));

    roomBookings.delete(booking);
    }

    @Transactional(readOnly = true)
    public List<RoomBookingResponse> getRoomBookingResponses(Long roomId, LocalDateTime from, LocalDateTime to) {
        return getRoomBookings(roomId, from, to).stream()
                .map(RoomBookingResponse::from)
                .toList();
    }

    @Transactional
    public RoomBookingResponse bookRoomResponse(Long roomId, LocalDateTime from, LocalDateTime to, String reason) {
        RoomBooking booking = bookRoom(roomId, from, to, reason);
        return  RoomBookingResponse.from(booking);
    }
}
