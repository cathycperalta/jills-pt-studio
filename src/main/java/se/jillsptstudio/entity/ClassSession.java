package se.jillsptstudio.entity;


import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class ClassSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "class_type_id", nullable = false)
    private ClassType classType;

    @ManyToOne
    @JoinColumn(name = "coach_profile_id")
    private CoachProfile coachProfile;

    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = false)
    private LocalDateTime endTime;

    @Column(nullable = false)
    private int maxParticipants;

    private String level;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private boolean published;

    @ManyToOne
    @JoinColumn(name = "class_series_id")
    private ClassSeries classSeries;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    protected  ClassSession() {}

    public ClassSession(ClassType classType, LocalDateTime startTime, LocalDateTime endTime, int maxParticipants, String level, BigDecimal price) {
        this.classType = classType;
        this.startTime = startTime;
        this.endTime = endTime;
        this.maxParticipants = maxParticipants;
        this.level = level;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public ClassType getClassType() {
        return classType;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public int getMaxParticipants() {
        return maxParticipants;
    }

    public String getLevel() {
        return level;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public boolean isPublished() {
        return published;
    }
    public ClassSeries getClassSeries() {
        return classSeries;
    }

    public void setClassSeries(ClassSeries classSeries) {
        this.classSeries = classSeries;
    }

    public CoachProfile getCoachProfile() {
        return coachProfile;
    }

    public void setCoachProfile(CoachProfile coachProfile) {
        this.coachProfile = coachProfile;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }
}
