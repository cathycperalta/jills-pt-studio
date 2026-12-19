package se.jillsptstudio.dto;

import se.jillsptstudio.entity.CoachProfile;
import se.jillsptstudio.enums.CoachApprovalStatus;

import java.util.List;

public record CoachProfileResponse(
        Long id,
        String displayName,
        String imageUrl,
        String bio,
        List<String> specialties,
        CoachApprovalStatus approvalStatus
) {

    public static CoachProfileResponse from(CoachProfile coach) {
        return new CoachProfileResponse(
                coach.getId(),
                coach.getUserProfile().getDisplayName(),
                coach.getImageUrl(),
                coach.getBio(),
                coach.getSpecialties(),
                coach.getApprovalStatus()
        );
    }
}
