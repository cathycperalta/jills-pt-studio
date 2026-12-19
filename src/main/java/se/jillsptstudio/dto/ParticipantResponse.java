package se.jillsptstudio.dto;

import se.jillsptstudio.entity.Booking;

public record ParticipantResponse(Long bookingId, String displayName)  {

    public static ParticipantResponse from(Booking booking) {
        return new ParticipantResponse(
                booking.getId(),
                booking.getUserProfile().getDisplayName()
        );
    }
}
