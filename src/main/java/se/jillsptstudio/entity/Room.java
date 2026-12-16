package se.jillsptstudio.entity;


import jakarta.persistence.*;

@Entity
public class Room {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, unique = true)
    private String name;

    @Column(length = 1000)
    private String description;

    @Column(length = 2048)
    private String imageUrl;

    @Column(nullable = false)
    private int capacity;

    protected Room() {}

    public Room(String name, String description, String imageUrl, int capacity) {
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
        this.capacity = capacity;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public int getCapacity() {
        return capacity;
    }
}
