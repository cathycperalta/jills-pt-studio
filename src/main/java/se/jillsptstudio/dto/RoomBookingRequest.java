package se.jillsptstudio.dto;

import java.time.LocalDateTime;

public record RoomBookingRequest(
        LocalDateTime startTime,
        LocalDateTime endTime,
        String reason
) {
}
