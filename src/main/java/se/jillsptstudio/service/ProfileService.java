package se.jillsptstudio.service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.jillsptstudio.dto.ClassSessionResponse;
import se.jillsptstudio.dto.ProfileResponse;
import se.jillsptstudio.entity.ClassSession;
import se.jillsptstudio.repository.UserProfileRepository;
import se.jillsptstudio.entity.UserProfile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;

/**
 * Hämtar och söker efter användarprofiler.
 * Visar, sparar och tar bort kundens sparade pass.
 */

@Service
public class ProfileService {

    private final UserProfileRepository users;
    private final ClassSessionService sessions;

    public ProfileService(UserProfileRepository users, ClassSessionService sessions){
        this.users = users;
        this.sessions = sessions;
    }

    public UserProfile getProfile(String keycloakId) {
        return users.findByKeycloakId(keycloakId)
                .orElseThrow(() -> new NoSuchElementException("Användaren finns inte."));
    }

    public List<ClassSession> getUpcomingSavedSessions(String keycloakId, LocalDateTime now) {
        UserProfile user = getProfile(keycloakId);
        return users.findUpcomingSavedSessions(user.getId(), now);
    }

    public List<ClassSession> getSavedSessions(String keycloakId) {
        UserProfile user = getProfile(keycloakId);
        return users.findSavedSessions(user.getId());
    }

    @Transactional
    public void saveSession(String keycloakId, Long sessionId) {
        UserProfile user = getProfile(keycloakId);
        ClassSession pass = sessions.getSession(sessionId);
        user.saveSession(pass);
    }


    @Transactional
    public void removeSavedSession(String keycloakId, Long sessionId) {
        UserProfile user = getProfile(keycloakId);
        user.getSavedSessions().removeIf(pass -> pass.getId().equals(sessionId));
    }

    public List<UserProfile> searchProfiles(String search) {
        if (search == null || search.isBlank()) {
            return List.of();
        }

        String name = search.trim().toLowerCase(Locale.ROOT);
        return users.findProfiles("%" + name + "%");
    }

    @Transactional(readOnly = true)
    public List<ClassSessionResponse> getSavedSessionResponses(String keycloakId, boolean upcoming) {
        List<ClassSession> saved = upcoming ?  getUpcomingSavedSessions(keycloakId, LocalDateTime.now()) : getSavedSessions(keycloakId);

        return saved.stream()
                .map(pass -> ClassSessionResponse.from(pass, sessions.getAvailableSpots(pass)))
                .toList();
    }

    @Transactional
    public ProfileResponse updateProfile(String keycloakId, String displayName, String imageUrl) {
        UserProfile profile = getProfile(keycloakId);
        profile.setDisplayName(displayName.trim());
        profile.setImageUrl(imageUrl);
        return ProfileResponse.from(profile);
    }

}
