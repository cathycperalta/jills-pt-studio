package se.jillsptstudio.dto;

import se.jillsptstudio.entity.Membership;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record MembershipResponse(
        Long id,
        String name,
        LocalDateTime startDate,
        LocalDate endDate
) {

    public static MembershipResponse from(Membership membership) {
        return new MembershipResponse(
                membership.getId(),
                membership.getPriceOption().getName(),
                membership.getStartDate(),
                membership.getEndDate()
        );
    }
}
