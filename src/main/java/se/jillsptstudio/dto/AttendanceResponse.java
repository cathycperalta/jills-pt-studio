package se.jillsptstudio.dto;

import se.jillsptstudio.entity.Attendance;

public record AttendanceResponse(
        Long id,
        Long bookingId,
        Long sessionId,
        boolean present
) {
    public static AttendanceResponse from(Attendance attendance) {
        return new AttendanceResponse(
                attendance.getId(),
                attendance.getBooking().getId(),
                attendance.getClassSession().getId(),
                attendance.isPresent()
        );
    }
}
