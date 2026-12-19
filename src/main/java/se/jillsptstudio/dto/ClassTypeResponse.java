package se.jillsptstudio.dto;

import se.jillsptstudio.entity.ClassType;

public record ClassTypeResponse(
        Long id,
        String name,
        String description,
        String imageUrl,
        String videoUrl
) {

    public static  ClassTypeResponse from(ClassType type) {
        return new ClassTypeResponse(
                type.getId(),
                type.getName(),
                type.getDescription(),
                type.getImageUrl(),
                type.getVideoUrl()
        );
    }
}
