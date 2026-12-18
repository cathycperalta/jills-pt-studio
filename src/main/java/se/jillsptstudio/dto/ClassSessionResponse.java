package se.jillsptstudio.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import se.jillsptstudio.entity.ClassSession;

public record ClassSessionResponse(
        Long id,
        String classTypeName,
        LocalDateTime startTime,
        LocalDateTime endTime,
        String coachName,
        String roomName,
        String level,
        BigDecimal price,
        long availableSpots
) {

    public static ClassSessionResponse from(ClassSession pass, long availableSpots) {
        String coachName = null;
        if (pass.getCoachProfile() != null) {
            coachName = pass.getCoachProfile().getUserProfile().getDisplayName();
        }

        String roomName = null;
        if (pass.getRoom() !=null) {
            roomName = pass.getRoom().getName();
        }

        return new ClassSessionResponse(
                pass.getId(),
                pass.getClassType().getName(),
                pass.getStartTime(),
                pass.getEndTime(),
                coachName,
                roomName,
                pass.getLevel(),
                pass.getPrice(),
                availableSpots
        );
    }
}
