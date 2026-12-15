package se.jillsptstudio.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class ClassSeries {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String name;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private int maxParticipants;

    protected ClassSeries() {}

    public ClassSeries(String name, BigDecimal price, int maxParticipants) {
        this.name = name;
        this.price = price;
        this.maxParticipants = maxParticipants;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getMaxParticipants() {
        return maxParticipants;
    }
}
