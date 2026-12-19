package se.jillsptstudio.dto;

import se.jillsptstudio.entity.UserProfile;

public record ProfileResponse(Long id, String displayName, String imageUrl, String bio) {

    public static ProfileResponse from(UserProfile profile) {
        return new ProfileResponse(
                profile.getId(),
                profile.getDisplayName(),
                profile.getImageUrl(),
                profile.getBio()
        );
    }
}