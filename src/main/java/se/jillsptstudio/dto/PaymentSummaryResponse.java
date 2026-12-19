package se.jillsptstudio.dto;

import java.math.BigDecimal;

public record PaymentSummaryResponse(BigDecimal totalPaid, BigDecimal totalRefunded) {
}
