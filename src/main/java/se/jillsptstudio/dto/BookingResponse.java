package se.jillsptstudio.dto;

import se.jillsptstudio.entity.Booking;
import se.jillsptstudio.enums.BookingStatus;

import java.time.LocalDateTime;

public record BookingResponse(
        Long id,
        Long sessionId,
        Long courseId,
        String name,
        LocalDateTime startTime,
        BookingStatus status
) {

    public static BookingResponse from(Booking booking,String name, LocalDateTime startTime) {
        Long sessionId = booking.getClassSession() == null
                ? null : booking.getClassSession().getId();
        Long courseId = booking.getClassSeries() == null
                ? null : booking.getClassSeries().getId();


        return new BookingResponse(
                booking.getId(),
                sessionId,
                courseId,
                name,
                startTime,
                booking.getStatus()
        );
    }
}
