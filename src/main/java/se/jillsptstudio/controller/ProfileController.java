package se.jillsptstudio.controller;


import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import se.jillsptstudio.dto.ClassSessionResponse;
import se.jillsptstudio.dto.ProfileResponse;
import se.jillsptstudio.dto.ProfileUpdateRequest;
import se.jillsptstudio.dto.TrainingStatsResponse;
import se.jillsptstudio.service.AttendanceService;
import se.jillsptstudio.service.ProfileService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
public class ProfileController {

    private final ProfileService profiles;
    private final AttendanceService attendance;

    public ProfileController(ProfileService profiles, AttendanceService attendance) {
        this.profiles = profiles;
        this.attendance = attendance;
    }

    @GetMapping("/api/me/profile")
    public ProfileResponse getMyProfile(@AuthenticationPrincipal Jwt jwt) {
        if (jwt == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
        return ProfileResponse.from((profiles.getProfile(jwt.getSubject())));
    }


    @GetMapping("/api/me/training-stats")
    public TrainingStatsResponse getMyTrainingStats(
            @AuthenticationPrincipal Jwt jwt,
            @RequestParam("from") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam("to") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        if (jwt == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
        long completedSessions = attendance.getMyVisits(jwt.getSubject(), from, to);
        return new TrainingStatsResponse(completedSessions);
    }

    @GetMapping("/api/me/saved-sessions")
    public List<ClassSessionResponse> getSavedSessions(
            @AuthenticationPrincipal Jwt jwt,
            @RequestParam(value = "upcoming", defaultValue = "true") boolean upcoming) {
        if (jwt == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
        return profiles.getSavedSessionResponses(jwt.getSubject(), upcoming);
    }

    @PutMapping("/api/me/saved-sessions/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void saveSession(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable("id") Long sessionId) {
        if (jwt == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
        profiles.saveSession(jwt.getSubject(), sessionId);
    }

    @DeleteMapping("/api/me/saved-sessions/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeSavedSession(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable("id") Long sessionId) {
        if (jwt == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
        profiles.removeSavedSession(jwt.getSubject(), sessionId);
    }

    @PutMapping("/api/me/profile")
    public ProfileResponse updateMyProfile(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody ProfileUpdateRequest request) {
        if (jwt == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
    }
        return profiles.updateProfile(jwt.getSubject(), request.displayName(), request.imageUrl());
    }
}
