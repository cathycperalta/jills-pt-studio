package se.jillsptstudio.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import se.jillsptstudio.dto.CoachProfileResponse;
import se.jillsptstudio.service.CoachProfileService;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.ResponseStatus;


import java.util.List;

@RestController
@RequestMapping("/api/coaches")
public class CoachProfileController {

    private final CoachProfileService coaches;

    public CoachProfileController(CoachProfileService coaches) {
        this.coaches = coaches;
    }

    @GetMapping
    public List<CoachProfileResponse> getCoaches() {
        return coaches.getCoachResponses();
    }

    @GetMapping("/{id}")
    public CoachProfileResponse getCoach(@PathVariable("id") Long id) {
        return  coaches.getCoachResponse(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Coachen finns inte."));
    }

    @GetMapping("/pending")
    public List<CoachProfileResponse> getPendingCoaches(Authentication authentication) {
        requireStaff(authentication);
        return coaches.getPendingCoachResponses();
    }

    @PutMapping("/{id}/approve")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void approveCoach(@PathVariable("id") Long id, Authentication authentication) {
        requireStaff(authentication);
        coaches.approveCoach(id);
    }

    private void requireStaff(Authentication authentication) {
        if (!(authentication instanceof JwtAuthenticationToken) || !authentication.isAuthenticated()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        boolean staff = authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_STAFF")
                        || authority.getAuthority().equals("ROLE_ADMIN"));

        if (!staff) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }
}
