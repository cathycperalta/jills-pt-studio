package se.jillsptstudio.controller;


import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import se.jillsptstudio.dto.*;

import se.jillsptstudio.service.PurchaseService;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
public class PurchaseController {

    private final PurchaseService purchases;

    public PurchaseController(PurchaseService purchases) {
        this.purchases = purchases;
    }


    @GetMapping("/api/prices")
    public List<PriceOptionResponse> getPrices() {
        return purchases.getPrices().stream()
                .map(PriceOptionResponse::from)
                .toList();
    }


    @GetMapping("/api/me/memberships")
    public List<MembershipResponse> getMemberships(
            @AuthenticationPrincipal Jwt jwt,
            @RequestParam(value = "validOn", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate validOn) {
        return purchases.getMembershipResponses(getKeycloakId(jwt), validOn);
    }


    @GetMapping("/api/me/clip-cards")
    public List<TrainingClipCardResponse> getClipCards(
            @AuthenticationPrincipal Jwt jwt,
            @RequestParam(value = "usableOn", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate usableOn) {
        return purchases.getClipCardResponses(getKeycloakId(jwt), usableOn);
    }

    @GetMapping("/api/me/payments/bookings")
    public List<PaymentResponse> getBookingPayments(@AuthenticationPrincipal Jwt jwt) {
        return purchases.getBookingPayments(getKeycloakId(jwt)).stream()
                .map(PaymentResponse::from)
                .toList();
    }

    @GetMapping("/api/me/payments/clip-cards")
    public List<PaymentResponse> getClipCardPayments(@AuthenticationPrincipal Jwt jwt) {
        return purchases.getClipCardPayments(getKeycloakId(jwt)).stream()
                .map(PaymentResponse::from)
                .toList();
    }

    @GetMapping("/api/me/payments/memberships")
    public List<PaymentResponse> getMembershipPayments(@AuthenticationPrincipal Jwt jwt) {
        return purchases.getMembershipPayments(getKeycloakId(jwt)).stream()
                .map(PaymentResponse::from)
                .toList();
    }


    @GetMapping("/api/staff/payments/summary")
    public PaymentSummaryResponse getPaymentSummary(
            @RequestParam("from")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)LocalDateTime from,
            @RequestParam("to")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)LocalDateTime to,
            Authentication authentication) {
        requireStaff(authentication);

        if (!to.isAfter(from)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Sluttiden måste vara efter starttiden.");
        }
        return new PaymentSummaryResponse(
                purchases.getTotalPaid(from, to),
                purchases.getTotalRefunded(from, to));
    }

    private String getKeycloakId(Jwt jwt) {
        if (jwt == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
        return jwt.getSubject();
    }

    private void requireStaff(Authentication authentication) {
        if (!(authentication instanceof JwtAuthenticationToken) || !authentication.isAuthenticated()) {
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
