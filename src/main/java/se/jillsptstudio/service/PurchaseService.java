package se.jillsptstudio.service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.jillsptstudio.dto.MembershipResponse;
import se.jillsptstudio.dto.TrainingClipCardResponse;
import se.jillsptstudio.entity.Membership;
import se.jillsptstudio.entity.Payment;
import se.jillsptstudio.entity.PriceOption;
import se.jillsptstudio.repository.MembershipRepository;
import se.jillsptstudio.repository.PaymentRepository;
import se.jillsptstudio.repository.PriceOptionRepository;
import se.jillsptstudio.repository.TrainingClipCardRepository;
import se.jillsptstudio.entity.TrainingClipCard;

import java.math.BigDecimal;
import java.time.LocalDate;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Hämtar priser, medlemskap, klippkort och kundens tidigare betalningar.
 * Summerar inbetalningar och återbetalningar för en vald period.
 */

@Service
public class PurchaseService {

    private final ProfileService profiles;
    private final PriceOptionRepository prices;
    private final MembershipRepository memberships;
    private final TrainingClipCardRepository cards;
    private final PaymentRepository payments;


    public PurchaseService(ProfileService profiles, PriceOptionRepository prices, MembershipRepository memberships, TrainingClipCardRepository cards, PaymentRepository payments) {
        this.profiles = profiles;
        this.prices = prices;
        this.memberships = memberships;
        this.cards = cards;
        this.payments = payments;
    }
    public List<PriceOption> getPrices() {
        return prices.findprises();
    }

    public List<Membership> getMemberships(String keycloakId) {
        Long userId = profiles.getProfile(keycloakId).getId();
        return memberships.findMemberships(userId);
    }

    public List<Membership> getValidMemberships(String keycloakId, LocalDate date) {
        Long userId = profiles.getProfile(keycloakId).getId();
        return memberships.findValidMemberships(userId, date);
    }

    public List<TrainingClipCard> getClipCards(String keycloakId) {
        Long userId = profiles.getProfile(keycloakId).getId();
        return cards.findClipCards(userId);
    }

    public List<TrainingClipCard> getUsableClipCards(String keycloakId, LocalDate date) {
        Long userId = profiles.getProfile(keycloakId).getId();
        return cards.findUsableClipCards(userId, date);
    }

    public List<Payment> getBookingPayments(String keycloakId) {
        Long userId = profiles.getProfile(keycloakId).getId();
        return payments.findBookingPayments(userId);
    }

    public List<Payment> getClipCardPayments(String keycloakId) {
        Long userId = profiles.getProfile(keycloakId).getId();
        return payments.findClipCardPayments(userId);
    }

    public List<Payment> getMembershipPayments(String keycloakId) {
        Long userId = profiles.getProfile(keycloakId).getId();
        return  payments.findMembershipPayments(userId);
    }

    public BigDecimal getTotalPaid(LocalDateTime from, LocalDateTime to) {
        BigDecimal total = payments.sumPaid(from, to);
        return total == null ? BigDecimal.ZERO :total;
    }

    public BigDecimal getTotalRefunded(LocalDateTime from, LocalDateTime to) {
        BigDecimal total = payments.sumRefunded(from, to);
        return total == null ? BigDecimal.ZERO : total;
    }


    @Transactional(readOnly = true)
    public List<MembershipResponse> getMembershipResponses(String keycloakId, LocalDate validOn) {
        List<Membership> result = validOn == null ? getMemberships(keycloakId) : getValidMemberships(keycloakId, validOn);

        return result.stream()
                .map(MembershipResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<TrainingClipCardResponse> getClipCardResponses(String keycloakId, LocalDate usableOn) {
        List<TrainingClipCard> result = usableOn == null ? getClipCards(keycloakId) : getUsableClipCards(keycloakId, usableOn);

        return  result.stream()
                .map(TrainingClipCardResponse::from)
                .toList();
    }
}
