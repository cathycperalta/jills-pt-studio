package se.jillsptstudio.dto;

import se.jillsptstudio.entity.Room;

public record RoomResponse(
        Long id,
        String name,
        String description,
        String imageUrl,
        int capacity
) {

    public static RoomResponse from(Room room) {
        return new RoomResponse(
                room.getId(),
                room.getName(),
                room.getDescription(),
                room.getImageUrl(),
                room.getCapacity()
        );
    }
}
