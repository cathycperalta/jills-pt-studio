package se.jillsptstudio.entity;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import se.jillsptstudio.enums.CoachApprovalStatus;

@Entity
public class CoachProfile {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @OneToOne(optional = false)
    @JoinColumn(name = "user_profile_id", nullable = false, unique = true)
    private UserProfile userProfile;

    @ElementCollection
    private List<String> specialties = new ArrayList<>();

    @Column(length = 1000)
    private String bio;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CoachApprovalStatus approvalStatus = CoachApprovalStatus.PENDING;

    protected CoachProfile() {}

    public CoachProfile(UserProfile userProfile, List<String> specialties, String bio) {
        this.userProfile = userProfile;
        this.specialties = new ArrayList<>(specialties);
        this.bio = bio;
    }

    public Long getId() {
        return id;
    }

    public UserProfile getUserProfile() {
        return userProfile;
    }

    public List<String> getSpecialties() {
        return specialties;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }
    public String getImageUrl() {
        return userProfile.getImageUrl();
    }

    public CoachApprovalStatus getApprovalStatus() {
        return approvalStatus;
    }
    public void approve() {
        this.approvalStatus = CoachApprovalStatus.APPROVED;
    }
}
