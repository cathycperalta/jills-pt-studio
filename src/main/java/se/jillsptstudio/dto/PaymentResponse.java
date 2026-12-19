package se.jillsptstudio.dto;

import se.jillsptstudio.entity.Payment;
import se.jillsptstudio.enums.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentResponse(
        Long id,
        BigDecimal amount,
        PaymentStatus status,
        LocalDateTime paidAt,
        LocalDateTime refundedAt
) {

    public static PaymentResponse from(Payment payment) {
        return new PaymentResponse(
                payment.getId(),
                payment.getAmount(),
                payment.getStatus(),
                payment.getPaidAt(),
                payment.getRefundedAt()
        );
    }
}
