package se.jillsptstudio.dto;

import se.jillsptstudio.entity.PriceOption;

import java.math.BigDecimal;

public record PriceOptionResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer validityDays,
        Integer numberOfClips
) {

    public static PriceOptionResponse from(PriceOption option) {
        return new PriceOptionResponse(
                option.getId(),
                option.getName(),
                option.getDescription(),
                option.getPrice(),
                option.getValidityDays(),
                option.getNumberOfClips()
        );
    }
}
