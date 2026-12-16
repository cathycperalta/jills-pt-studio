package se.jillsptstudio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.jillsptstudio.entity.Payment;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Hämtar kundens betalningar för bokningar, klippkort och medlemskap.
 * Räknar ihop hur mycket som betalats in och hur mycket som betalats tillbaka
 * under en vald period.
 */

public interface PaymentRepository extends JpaRepository<Payment, Long> {

@Query("""
       SELECT payment FROM Payment payment
       WHERE payment.booking.userProfile.id = :userId
       ORDER BY payment.id DESC
       """)
List<Payment> findBookingPayments(@Param("userId") Long userId);


@Query("""
       SELECT payment FROM Payment payment
       WHERE payment.trainingClipCard.userProfile.id = :userId
       ORDER BY payment.id DESC
       """)
List<Payment> findClipCardPayments(@Param("userId") Long userId);

@Query("""
       SELECT payment FROM Payment payment
       WHERE payment.membership.userProfile.id = :userId
       ORDER BY payment.id DESC
       """)
List<Payment> findMembershipPayments(@Param("userId") Long userId);


@Query("""
       SELECT SUM(payment.amount) FROM Payment payment
       WHERE payment.paidAt >= :from AND payment.paidAt < :to
       """)
    BigDecimal sumPaid(@Param("from")LocalDateTime from, @Param("to") LocalDateTime to);



@Query("""
       SELECT SUM(payment.amount) FROM Payment payment
       WHERE payment.refundedAt >= :from AND payment.refundedAt < :to
       """)
BigDecimal sumRefunded(@Param("from") LocalDateTime from, @Param("to") LocalDateTime to);

}
