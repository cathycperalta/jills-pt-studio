package se.jillsptstudio.controller;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import se.jillsptstudio.dto.BookingResponse;
import se.jillsptstudio.service.BookingService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import se.jillsptstudio.dto.BookingRequest;

import java.time.LocalDateTime;

import java.util.List;

@RestController
public class BookingController {

    private final BookingService bookings;

    public BookingController(BookingService bookings) {
        this.bookings = bookings;
    }

    @GetMapping("/api/me/bookings")
    public List<BookingResponse> getMyBookings(@AuthenticationPrincipal Jwt jwt) {
        if (jwt == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        return bookings.getMyBookingResponses(jwt.getSubject());
    }

    @PostMapping("/api/sessions/{id}/bookings")
    @ResponseStatus(HttpStatus.CREATED)
    public BookingResponse bookSession(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable("id") Long sessionId,
            @RequestBody(required = false) BookingRequest request) {
        if (jwt == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        Long clipCardId = request == null ? null : request.clipCardId();
        return bookings.bookSessionResponse(jwt.getSubject(), sessionId, clipCardId, LocalDateTime.now());
    }

    @PostMapping("/api/courses/{id}/bookings")
    @ResponseStatus(HttpStatus.CREATED)
    public BookingResponse bookCourse(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable("id") Long courseId) {
        if (jwt == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        return bookings.bookCourseResponse(jwt.getSubject(), courseId, LocalDateTime.now());
    }

    @DeleteMapping("/api/me/bookings/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelBooking(@AuthenticationPrincipal Jwt jwt,
                              @PathVariable("id") Long bookingId) {
        if (jwt == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        bookings.cancelBooking(jwt.getSubject(), bookingId, LocalDateTime.now());
    }
}
