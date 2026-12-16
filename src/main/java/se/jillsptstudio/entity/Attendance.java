package se.jillsptstudio.entity;


import jakarta.persistence.*;

@Entity
@Table(uniqueConstraints = @UniqueConstraint( columnNames = {"booking_id", "class_session_id"}))
public class Attendance {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(optional = false)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @ManyToOne(optional = false)
    @JoinColumn(name = "class_session_id", nullable = false)
    private ClassSession classSession;

    @Column(nullable = false)
    private boolean present;

    protected Attendance() {}

    public Attendance(Booking booking, ClassSession classSession, boolean present) {
        this.booking = booking;
        this.classSession = classSession;
        this.present = present;
    }

    public Long getId() {
        return id;
    }

    public Booking getBooking() {
        return booking;
    }

    public ClassSession getClassSession() {
        return classSession;
    }

    public boolean isPresent() {
        return present;
    }

    public void setPresent(boolean present) {
        this.present = present;
    }
}
