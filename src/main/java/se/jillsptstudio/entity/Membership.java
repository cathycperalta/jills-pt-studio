package se.jillsptstudio.entity;


import jakarta.persistence.*;


import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Membership {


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
    private LocalDateTime startDate;

    private LocalDate endDate;

    protected Membership() {}

    public Membership(UserProfile userProfile, PriceOption priceOption, LocalDateTime startDate, LocalDate endDate) {
        this.userProfile = userProfile;
        this.priceOption = priceOption;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Long getId() {
        return id;
    }

    public UserProfile getUserProfile() {
        return userProfile;
    }

    public PriceOption getPriceOption() {
        return priceOption;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }
}
