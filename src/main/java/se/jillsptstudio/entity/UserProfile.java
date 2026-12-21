package se.jillsptstudio.entity;


import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, unique = true)
    private String keycloakId;


    @Column(nullable = false)
    private String displayName;

    @Column(length = 2048)
    private String imageUrl;

    @Column(length = 1000)
    private String bio;

    @ManyToMany
    @JoinTable( name = "saved_class_sessions",joinColumns = @JoinColumn(name = "user_profile_id"), inverseJoinColumns =  @JoinColumn(name = "class_session_id"))

    private Set<ClassSession> savedSessions = new HashSet<>();

    protected UserProfile() {}

    public UserProfile(String keycloakId, String displayName) {
        this.keycloakId = keycloakId;
        this.displayName = displayName;
    }

    public Long getId() {
        return id;
    }

    public String getKeycloakId() {
        return keycloakId;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }
    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public Set<ClassSession> getSavedSessions() {
        return savedSessions;
    }

    public void saveSession(ClassSession session) {
        savedSessions.add(session);
    }

    public void removeSavedSession(ClassSession session) {
        savedSessions.remove(session);
    }
}
