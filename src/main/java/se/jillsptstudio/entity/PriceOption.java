package se.jillsptstudio.entity;


import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class PriceOption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String name;


    @Column(length = 1000)
    private String description;


    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;


    private Integer validityDays;

    private Integer numberOfClips;

    @Column(nullable = false)
    private boolean active = true;


    protected PriceOption() {}

    public PriceOption(String name, String description, BigDecimal price, Integer validityDays, Integer numberOfClips) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.validityDays = validityDays;
        this.numberOfClips = numberOfClips;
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

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getValidityDays() {
        return validityDays;
    }

    public Integer getNumberOfClips() {
        return numberOfClips;
    }

    public boolean isActive() {
        return active;
    }
}
