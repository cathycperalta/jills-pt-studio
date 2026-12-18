package se.jillsptstudio.entity;


import jakarta.persistence.*;
import se.jillsptstudio.enums.BookingStatus;

import java.time.LocalDateTime;



@Entity
@Table(uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_profile_id", "class_session_id"}),
        @UniqueConstraint(columnNames = {"user_profile_id", "class_series_id"})
})
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(optional = false)
    @JoinColumn(name = "user_profile_id", nullable = false)
    private UserProfile userProfile;

    @ManyToOne
    @JoinColumn(name = "class_session_id")
    private ClassSession classSession;

    @ManyToOne
    @JoinColumn(name = "class_series_id")
    private ClassSeries classSeries;

    @ManyToOne
    @JoinColumn(name = "training_clip_card_id")
    private TrainingClipCard trainingClipCard;

    @Column(nullable = false)
    private LocalDateTime bookedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status = BookingStatus.CONFIRMED;

    protected  Booking() {}

    public Booking(UserProfile userProfile, ClassSession classSession) {
        this.userProfile = userProfile;
        this.classSession = classSession;
        this.bookedAt = LocalDateTime.now();
    }

    public Booking(UserProfile userProfile, ClassSeries classSeries) {
        this.userProfile = userProfile;
        this.classSeries = classSeries;
        this.bookedAt = LocalDateTime.now();
    }

    public Booking(UserProfile userProfile, ClassSession classSession,
                   TrainingClipCard trainingClipCard) {
        this(userProfile, classSession);
        this.trainingClipCard = trainingClipCard;
    }

    public Long getId() {
        return id;
    }

    public UserProfile getUserProfile() {
        return userProfile;
    }

    public ClassSession getClassSession() {
        return classSession;
    }

    public LocalDateTime getBookedAt() {
        return bookedAt;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public ClassSeries getClassSeries() {
        return classSeries;
    }

    public TrainingClipCard getTrainingClipCard() {
        return trainingClipCard;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public void setTrainingClipCard(TrainingClipCard trainingClipCard) {
        this.trainingClipCard = trainingClipCard;
    }
}
