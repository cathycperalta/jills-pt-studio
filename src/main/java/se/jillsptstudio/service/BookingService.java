package se.jillsptstudio.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.jillsptstudio.dto.BookingResponse;
import se.jillsptstudio.entity.Booking;
import se.jillsptstudio.entity.ClassSeries;
import se.jillsptstudio.entity.ClassSession;
import se.jillsptstudio.entity.TrainingClipCard;
import se.jillsptstudio.entity.UserProfile;
import se.jillsptstudio.enums.BookingStatus;
import se.jillsptstudio.exception.BookingNotFoundException;
import se.jillsptstudio.exception.CapacityExceededException;
import se.jillsptstudio.exception.ClassSessionNotFoundException;
import se.jillsptstudio.repository.BookingRepository;
import se.jillsptstudio.repository.ClassSeriesRepository;
import se.jillsptstudio.repository.ClassSessionRepository;
import se.jillsptstudio.repository.TrainingClipCardRepository;



import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Bokar och avbokar pass och kurser.
 * Kontrollerar lediga platser och uppdaterar klippkort när de används.
 * Hämtar kundens bokningar och deltagarlistan till personalvyn.
 */
@Service
@Transactional(readOnly = true)
public class BookingService {

    private final BookingRepository bookings;
    private final ClassSessionRepository sessions;
    private final ClassSeriesRepository courses;
    private final TrainingClipCardRepository cards;
    private final ProfileService profiles;

    public BookingService(BookingRepository bookings,
                          ClassSessionRepository sessions,
                          ClassSeriesRepository courses,
                          TrainingClipCardRepository cards,
                          ProfileService profiles) {
        this.bookings = bookings;
        this.sessions = sessions;
        this.courses = courses;
        this.cards = cards;
        this.profiles = profiles;
    }

    public List<Booking> getMyBookings(String keycloakId) {
        UserProfile user = profiles.getProfile(keycloakId);
        return bookings.findMyBookings(user.getId());
    }

    public List<BookingResponse> getMyBookingResponses(String keycloakId) {
        return getMyBookings(keycloakId).stream()
                .map(this::toBookingResponse)
                .toList();
    }

    public List<Booking> getParticipants(Long sessionId, Long courseId) {
        return bookings.findParticipants(sessionId, courseId, BookingStatus.CONFIRMED);
    }

    @Transactional
    public Booking bookSession(String keycloakId, Long sessionId,
                               Long cardId, LocalDateTime now) {
        UserProfile user = profiles.getProfile(keycloakId);
        ClassSession pass = sessions.findSession(sessionId)
                .orElseThrow(() -> new ClassSessionNotFoundException());
        checkStart(pass.getStartTime(), now);

        Long courseId = null;
        if (pass.getClassSeries() != null) {
            courseId = pass.getClassSeries().getId();
            Booking courseBooking = bookings.findCourseBooking(user.getId(), courseId)
                    .orElse(null);
            if (isConfirmed(courseBooking)) {
                throw new IllegalStateException("Du har redan bokat kursen.");
            }
        }

        Booking existing = bookings.findSessionBooking(user.getId(), sessionId)
                .orElse(null);
        checkSpots(pass, existing, courseId);

        TrainingClipCard card = null;
        if (cardId != null) {
            card = useClipCard(user.getId(), cardId, pass.getStartTime().toLocalDate());
        }

        // Återanvänd bokningen om kunden har avbokat passet tidigare.
        if (existing != null) {
            existing.setTrainingClipCard(card);
            existing.setStatus(BookingStatus.CONFIRMED);
            return bookings.save(existing);
        }

        if (card == null) {
            return bookings.save(new Booking(user, pass));
        }
        return bookings.save(new Booking(user, pass, card));
    }

    @Transactional
    public BookingResponse bookSessionResponse(String keycloakId, Long sessionId, Long clipCardId, LocalDateTime now) {
        Booking booking = bookSession(keycloakId, sessionId, clipCardId, now);
        return  toBookingResponse(booking);
    }

    @Transactional
    public Booking bookCourse(String keycloakId, Long courseId, LocalDateTime now) {
        UserProfile user = profiles.getProfile(keycloakId);
        ClassSeries course = courses.findById(courseId)
                .orElseThrow(() -> new NoSuchElementException("Kursen finns inte."));

        List<ClassSession> passes = sessions.findCourseSessions(courseId);
        if (passes.isEmpty()) {
            throw new IllegalStateException("Kursen har inga publicerade pass.");
        }
        checkStart(passes.get(0).getStartTime(), now);

        Booking existing = bookings.findCourseBooking(user.getId(), courseId)
                .orElse(null);
        if (isConfirmed(existing)) {
            throw new IllegalStateException("Du har redan bokat kursen.");
        }

        long booked = bookings.countBookings(null, courseId, BookingStatus.CONFIRMED);
        if (booked >= course.getMaxParticipants()) {
            throw new CapacityExceededException();
        }

        // En kursbokning tar en plats på varje tillfälle.
        for (ClassSession pass : passes) {
            Booking direct = bookings.findSessionBooking(user.getId(), pass.getId())
                    .orElse(null);
            checkSpots(pass, direct, courseId);
        }

        if (existing != null) {
            existing.setStatus(BookingStatus.CONFIRMED);
            return bookings.save(existing);
        }
        return bookings.save(new Booking(user, course));
    }

    public BookingResponse bookCourseResponse(String keycloakId, Long courseId, LocalDateTime now){
        Booking booking = bookCourse(keycloakId, courseId, now);
        return toBookingResponse(booking);
    }

    @Transactional
    public Booking cancelBooking(String keycloakId, Long bookingId, LocalDateTime now) {
        UserProfile user = profiles.getProfile(keycloakId);
        Booking booking = bookings.findMyBooking(bookingId, user.getId())
                .orElseThrow(() -> new BookingNotFoundException());

        if (!isConfirmed(booking)) {
            return booking;
        }

        ClassSession pass = booking.getClassSession();
        if (pass != null) {
            checkStart(pass.getStartTime(), now);
        } else {
            List<ClassSession> passes = sessions.findCourseSessions(
                    booking.getClassSeries().getId()
            );
            if (!passes.isEmpty()) {
                checkStart(passes.get(0).getStartTime(), now);
            }
        }

        // Lägg tillbaka klippet om kunden använde ett klippkort.
        TrainingClipCard card = booking.getTrainingClipCard();
        if (card != null) {
            card.setRemainingClips(card.getRemainingClips() + 1);
        }

        booking.setStatus(BookingStatus.CANCELLED);
        return bookings.save(booking);
    }

    private void checkSpots(ClassSession pass, Booking existing, Long courseId) {
        if (isConfirmed(existing)) {
            throw new IllegalStateException("Du har redan bokat passet.");
        }

        long booked = bookings.countBookings(pass.getId(), courseId, BookingStatus.CONFIRMED);
        if (booked >= pass.getMaxParticipants()) {
            throw new CapacityExceededException();
        }
    }

    private TrainingClipCard useClipCard(Long userId, Long cardId, LocalDate date) {
        for (TrainingClipCard card : cards.findUsableClipCards(userId, date)) {
            if (card.getId().equals(cardId)) {
                card.setRemainingClips(card.getRemainingClips() - 1);
                return card;
            }
        }
        throw new IllegalStateException("Klippkortet kan inte användas för passet.");
    }

    private boolean isConfirmed(Booking booking) {
        return booking != null && booking.getStatus() == BookingStatus.CONFIRMED;
    }

    private void checkStart(LocalDateTime start, LocalDateTime now) {
        if (!start.isAfter(now)) {
            throw new IllegalStateException("Passet eller kursen har redan börjat.");
        }
    }

    private BookingResponse toBookingResponse(Booking booking) {
        ClassSession pass = booking.getClassSession();
        if (pass != null) {
            return BookingResponse.from(booking, pass.getClassType().getName(),pass.getStartTime());
        }

        ClassSeries course = booking.getClassSeries();
        List<ClassSession> passes = sessions.findCourseSessions(course.getId());
        LocalDateTime startTime = passes.isEmpty() ? null : passes.get(0).getStartTime();

        return BookingResponse.from(booking, course.getName(), startTime);
    }
}