package se.jillsptstudio.controller;


import jakarta.websocket.server.PathParam;
import org.springframework.data.repository.query.Param;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.parameters.P;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import se.jillsptstudio.dto.RoomBookingRequest;
import se.jillsptstudio.dto.RoomBookingResponse;
import se.jillsptstudio.dto.RoomResponse;
import se.jillsptstudio.service.RoomService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService rooms;

    public RoomController(RoomService rooms) {
        this.rooms = rooms;
    }

    @GetMapping
    public List<RoomResponse> getRooms() {
        return rooms.getRooms().stream()
                .map(RoomResponse::from)
                .toList();
    }

    @GetMapping("/{id}")
    public RoomResponse getRoom(@PathVariable("id") Long id) {
        return rooms.getRoom(id)
                .map(RoomResponse::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rummet finns inte."));
    }

    @GetMapping("/by-name")
    public RoomResponse getRoomByName(@RequestParam("name") String name) {
        return rooms.getRoomByName(name)
                .map(RoomResponse::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Rummet finns inte."));
    }

    @GetMapping("/{id}/availability")
    public boolean isRoomAvailable(
            @PathVariable("id") Long roomId,
            @RequestParam("from") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)LocalDateTime from,
            @RequestParam("to") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)LocalDateTime to,
            Authentication authentication) {
        requireStaff(authentication);
        checkPeriod(from, to);

        if (rooms.getRoom(roomId).isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Rummet finns inte.");
        }

        return rooms.isRoomAvailable(roomId, from, to);
    }


    @GetMapping("/bookings")
    public List<RoomBookingResponse> getRoomBookings(
            @RequestParam(value = "roomId", required = false) Long roomId,
            @RequestParam("from") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)LocalDateTime from,
            @RequestParam("to") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)LocalDateTime to,
            Authentication authentication) {
        requireStaff(authentication);
        checkPeriod(from, to);
        return rooms.getRoomBookingResponses(roomId, from, to);
    }


    @PostMapping("/{id}/bookings")
    @ResponseStatus(HttpStatus.CREATED)
    public RoomBookingResponse bookRoom(
            @PathVariable("id") Long roomId,
            @RequestBody RoomBookingRequest request,
            Authentication authentication) {
        requireStaff(authentication);
        checkPeriod(request.startTime(), request.endTime());

        if (request.reason() == null || request.reason().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Ange varför rummet ska reserveras.");
        }
        return rooms.bookRoomResponse(roomId, request.startTime(), request.endTime(), request.reason());
    }

    @DeleteMapping("/bookings/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelRoomBooking(
            @PathVariable("id") Long bookingId, Authentication authentication) {
        requireStaff(authentication);
        rooms.cancelRoomBooking(bookingId);
    }

    private  void checkPeriod(LocalDateTime from, LocalDateTime to) {
        if (from == null || to == null || !to.isAfter(from)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ange en starttid och en sluttid efter starttiden.");
        }
    }
    private void requireStaff(Authentication authentication) {
        if (!(authentication instanceof JwtAuthenticationToken)
                || !authentication.isAuthenticated()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        boolean staff = authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_STAFF")
                        || authority.getAuthority().equals("ROLE_ADMIN"));

        if (!staff) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }
}

