package se.jillsptstudio.entity;


import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class TrainingClipCard {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@ManyToOne(optional = false)
@JoinColumn(name = "user_profile_id", nullable = false)
private UserProfile userProfile;

@ManyToOne(optional = false)
@JoinColumn(name = "price_option_id", nullable = false)
private PriceOption priceOption;

@Column(nullable = false)
    private LocalDate startDate;

private LocalDate endDate;

@Column(nullable = false)
    private int remainingClips;

protected TrainingClipCard() {}

    public TrainingClipCard(UserProfile userProfile, PriceOption priceOption, LocalDate startDate, LocalDate endDate, int remainingClips) {
        this.userProfile = userProfile;
        this.priceOption = priceOption;
        this.startDate = startDate;
        this.endDate = endDate;
        this.remainingClips = remainingClips;
    }

    public Long getId() {
        return id;
    }

    public UserProfile getUserProfile() {
        return userProfile;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public PriceOption getPriceOption() {
        return priceOption;
    }

    public int getRemainingClips() {
        return remainingClips;
    }

    public void setRemainingClips(int remainingClips) {
        this.remainingClips = remainingClips;
    }
}
