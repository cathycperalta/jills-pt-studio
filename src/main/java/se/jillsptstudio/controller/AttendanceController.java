package se.jillsptstudio.controller;


import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import se.jillsptstudio.dto.AttendanceRequest;
import se.jillsptstudio.dto.AttendanceResponse;
import se.jillsptstudio.dto.ParticipantResponse;
import se.jillsptstudio.service.AttendanceService;


import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/sessions/{id}")
public class AttendanceController {

    private final AttendanceService attendance;

    public AttendanceController(AttendanceService attendance) {
        this.attendance = attendance;
    }

    @GetMapping("/participants")
    public List<ParticipantResponse> getParticipants(
            @PathVariable("id") Long sessionId,
            Authentication authentication) {
        requireStaff(authentication);
        return attendance.getParticipantResponses(sessionId);
    }

    @GetMapping("/attendance")
    public List<AttendanceResponse> getAttendance(
            @PathVariable("id") Long sessionId,
            Authentication authentication) {
        requireStaff(authentication);
        return attendance.getAttendanceResponses(sessionId);
    }

    @PutMapping("/attendance")
    public AttendanceResponse recordAttendance(
            @PathVariable("id") Long sessionId,
            @RequestBody AttendanceRequest request,
            Authentication authentication) {
        requireStaff(authentication);

        if (request.bookingId() == null || request.present() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ange bokning och närvaro.");
        }
        return attendance.recordAttendanceResponse(request.bookingId(), sessionId, request.present(), LocalDateTime.now());
    }

    private void requireStaff(Authentication authentication) {
        if (!(authentication instanceof JwtAuthenticationToken)
                || !authentication.isAuthenticated()) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
    }

        boolean staff = authentication.getAuthorities().stream()
                .anyMatch(authority -> "ROLE_STAFF".equals(authority.getAuthority())
                        || "ROLE_ADMIN".equals(authority.getAuthority()));

        if (!staff) {
        throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
    }
}
