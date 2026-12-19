package se.jillsptstudio.dto;

import se.jillsptstudio.entity.ClassSeries;

import java.math.BigDecimal;

public record ClassSeriesResponse(
        Long id,
        String name,
        BigDecimal price,
        int maxParticipants,
        int sessionCount
) {

    public static ClassSeriesResponse from(ClassSeries course, int sessionCount) {
        return new ClassSeriesResponse(
                course.getId(),
                course.getName(),
                course.getPrice(),
                course.getMaxParticipants(),
                sessionCount
        );
    }
}
