package se.jillsptstudio.service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.jillsptstudio.dto.AttendanceResponse;
import se.jillsptstudio.dto.ParticipantResponse;
import se.jillsptstudio.entity.Attendance;
import se.jillsptstudio.entity.Booking;
import se.jillsptstudio.entity.ClassSession;
import se.jillsptstudio.enums.BookingStatus;
import se.jillsptstudio.exception.BookingNotFoundException;
import se.jillsptstudio.exception.ClassSessionNotFoundException;
import se.jillsptstudio.repository.AttendanceRepository;
import se.jillsptstudio.repository.BookingRepository;
import se.jillsptstudio.repository.ClassSessionRepository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Visar och registrerar närvaro för ett pass.
 * Räknar också hur många pass en kund har deltagit i under en vald period.
 */

@Service
public class AttendanceService {

    private final AttendanceRepository attendance;
    private final BookingRepository bookings;
    private final ClassSessionRepository sessions;
    private final ProfileService profiles;


    public AttendanceService(AttendanceRepository attendance, BookingRepository bookings, ClassSessionRepository sessions, ProfileService profiles) {
        this.attendance = attendance;
        this.bookings = bookings;
        this.sessions = sessions;
        this.profiles = profiles;
    }

    public List<Attendance> getSessionAttendance(Long sessionId) {
        return attendance.findSessionAttendance(sessionId);
    }

    public long getMyVisits(String keycloakId, LocalDateTime from, LocalDateTime to) {
        Long userId = profiles.getProfile(keycloakId).getId();
        return attendance.countVisits(userId, from, to);
    }

    @Transactional
    public Attendance recordAttendance(Long bookingId, Long sessionId, boolean present, LocalDateTime now) {
        Booking booking = bookings.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException());


        ClassSession pass = sessions.findById(sessionId)
                .orElseThrow(() -> new ClassSessionNotFoundException());

        if (pass.getStartTime().isAfter(now)) {
            throw new IllegalStateException("Passet har inte börjat än.");
        }

        if (booking.getStatus() != BookingStatus.CONFIRMED || !isBookingForSession(booking, pass)) {
            throw new IllegalStateException("Det finns ingen bekräftad bokning för det här tillfället.");
        }

        Attendance entry = attendance.findAttendance(bookingId, sessionId)
                .orElseGet(() -> new Attendance(booking, pass, present));


        entry.setPresent(present);
        return attendance.save(entry);
    }

    private boolean isBookingForSession(Booking booking, ClassSession pass) {
        if (booking.getClassSession() != null) {
            return booking.getClassSession().getId().equals(pass.getId());
        }

        return booking.getClassSeries() != null
                && pass.getClassSeries() != null
                && booking.getClassSeries().getId().equals(pass.getClassSeries().getId());
    }

    @Transactional(readOnly = true)
    public List<ParticipantResponse> getParticipantResponses(Long sessionId) {
        ClassSession pass = sessions.findById(sessionId)
                .orElseThrow(() -> new ClassSessionNotFoundException());

        Long courseId = pass.getClassSeries() == null ? null : pass.getClassSeries().getId();

        return bookings.findParticipants(sessionId, courseId, BookingStatus.CONFIRMED)
                .stream()
                .map(ParticipantResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<AttendanceResponse> getAttendanceResponses(Long sessionId) {
        return getSessionAttendance(sessionId).stream()
                .map(AttendanceResponse::from)
                .toList();
    }


    @Transactional
    public AttendanceResponse recordAttendanceResponse(Long bookingId, Long sessionId, boolean present, LocalDateTime now) {
        Attendance entry = recordAttendance(bookingId, sessionId, present, now);
        return AttendanceResponse.from(entry);
    }
}
