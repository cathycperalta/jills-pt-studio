package se.jillsptstudio.dto;

public record AttendanceRequest(
        Long bookingId,
        Boolean present
) {
}
