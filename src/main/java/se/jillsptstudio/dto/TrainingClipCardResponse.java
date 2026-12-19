package se.jillsptstudio.dto;

import se.jillsptstudio.entity.TrainingClipCard;

import java.time.LocalDate;

public record TrainingClipCardResponse(
        Long id,
        String name,
        LocalDate startDate,
        LocalDate endDate,
        int remainingClips
) {

    public static TrainingClipCardResponse from(TrainingClipCard card) {
        return new TrainingClipCardResponse(
                card.getId(),
                card.getPriceOption().getName(),
                card.getStartDate(),
                card.getEndDate(),
                card.getRemainingClips()
        );
    }
}
