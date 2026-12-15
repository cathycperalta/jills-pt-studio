package se.jillsptstudio.entity;

import jakarta.persistence.*;
import se.jillsptstudio.enums.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
public class Payment {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;


    @ManyToOne
    @JoinColumn(name = "training_clip_card_id")
    private TrainingClipCard trainingClipCard;

    @ManyToOne
    @JoinColumn(name = "membership_id")
    private Membership membership;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status = PaymentStatus.PENDING;


    private LocalDateTime paidAt;

    private LocalDateTime refundedAt;

    protected Payment() {
    }

    public Payment(Booking booking, BigDecimal amount) {
        this.booking = booking;
        this.amount = amount;
    }

    public Payment(TrainingClipCard trainingClipCard, BigDecimal amount) {
        this.trainingClipCard = trainingClipCard;
        this.amount = amount;
    }

    public Payment(Membership membership, BigDecimal amount) {
        this.membership = membership;
        this.amount = amount;
    }

    public Long getId() {
        return id;
    }

    public Booking getBooking() {
        return booking;
    }

    public TrainingClipCard getTrainingClipCard() {
        return trainingClipCard;
    }

    public Membership getMembership() {
        return membership;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public LocalDateTime getPaidAt() {
        return paidAt;
    }

    public LocalDateTime getRefundedAt() {
        return refundedAt;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public void setPaidAt(LocalDateTime paidAt) {
        this.paidAt = paidAt;
    }

    public void setRefundedAt(LocalDateTime refundedAt) {
        this.refundedAt = refundedAt;
    }

}
