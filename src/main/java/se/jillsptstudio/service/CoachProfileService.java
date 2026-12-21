package se.jillsptstudio.service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.jillsptstudio.dto.CoachProfileResponse;
import se.jillsptstudio.entity.CoachProfile;
import se.jillsptstudio.enums.CoachApprovalStatus;
import se.jillsptstudio.repository.CoachProfileRepository;

import java.util.NoSuchElementException;
import java.util.Optional;

import java.util.List;

/**
 * Visar godkända coacher och deras profiler för kunden.
 * Hämtar coacher som väntar på godkännande och låter personalen godkänna dem.
 */

@Service
public class CoachProfileService {

    private final CoachProfileRepository coaches;

    public CoachProfileService(CoachProfileRepository coaches) {
        this.coaches = coaches;
    }

    public List<CoachProfile> getCoaches()  {
        return coaches.findCoaches(CoachApprovalStatus.APPROVED);
    }

    public Optional<CoachProfile> getCoach(Long id) {
        return coaches.findCoach(id, CoachApprovalStatus.APPROVED);
    }

    public List<CoachProfile> getPendingCoaches() {
        return coaches.findCoaches(CoachApprovalStatus.PENDING);
    }

    @Transactional
    public void approveCoach(Long id) {
        CoachProfile coach = coaches.findById(id)
        .orElseThrow(() -> new NoSuchElementException("Coachen finns inte."));
        coach.approve();
    }

    @Transactional(readOnly = true)
    public List<CoachProfileResponse> getCoachResponses() {
        return getCoaches().stream()
                .map(CoachProfileResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<CoachProfileResponse> getCoachResponse(Long id) {
        return getCoach(id).map(CoachProfileResponse::from);
    }

    @Transactional(readOnly = true)
    public List<CoachProfileResponse> getPendingCoachResponses() {
        return getPendingCoaches().stream()
                .map(CoachProfileResponse::from)
                .toList();
    }

}

