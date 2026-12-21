package se.jillsptstudio.dto;

import jakarta.validation.constraints.NotBlank;

public record ProfileUpdateRequest(
        @NotBlank(message = "Ange namnet som ska visas på din profil.")
        String displayName,
        String imageUrl
) {
}
