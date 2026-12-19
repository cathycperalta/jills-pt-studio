package se.jillsptstudio.dto;

import se.jillsptstudio.entity.RoomBooking;

import java.time.LocalDateTime;

public record RoomBookingResponse(
        Long id,
        Long roomId,
        String roomName,
        LocalDateTime startTime,
        LocalDateTime endTime,
        String reason
) {

    public static RoomBookingResponse from(RoomBooking booking) {
        return new RoomBookingResponse(
                booking.getId(),
                booking.getRoom().getId(),
                booking.getRoom().getName(),
                booking.getStartTime(),
                booking.getEndTime(),
                booking.getReason()
        );
    }
}
