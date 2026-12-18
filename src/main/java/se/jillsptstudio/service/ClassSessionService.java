package se.jillsptstudio.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import se.jillsptstudio.dto.ClassSessionResponse;
import se.jillsptstudio.entity.ClassSeries;
import se.jillsptstudio.entity.ClassSession;
import se.jillsptstudio.entity.ClassType;
import se.jillsptstudio.enums.BookingStatus;
import se.jillsptstudio.repository.BookingRepository;
import se.jillsptstudio.repository.ClassSeriesRepository;
import se.jillsptstudio.repository.ClassSessionRepository;
import se.jillsptstudio.repository.ClassTypeRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Optional;


@Service
@Transactional(readOnly = true)
public class ClassSessionService {

    private final ClassSessionRepository sessions;
    private final ClassTypeRepository types;
    private final ClassSeriesRepository courses;
    private final BookingRepository bookings;

    public ClassSessionService(ClassSessionRepository sessions, ClassTypeRepository types,
                               ClassSeriesRepository courses, BookingRepository bookings) {
        this.sessions = sessions;
        this.types = types;
        this.courses = courses;
        this.bookings = bookings;
    }

    public List<ClassSession> getWeekSessions(LocalDate monday, Long typeId,
                                              Long coachId, String level, String search) {

        return sessions.findWeekSessions(monday.atStartOfDay(), monday.plusWeeks(1).atStartOfDay(),
                typeId, coachId, optionalText(level), searchPattern(search));
    }

    public List<ClassSessionResponse> getWeekResponses(
            LocalDate monday, Long typeId, Long coachId, String level, String search) {
        return getWeekSessions(monday, typeId, coachId, level, search)
                .stream()
                .map(pass -> ClassSessionResponse.from(pass, getAvailableSpots(pass)))
                .toList();
    }

    public ClassSession getSession(Long id) {

        return sessions.findSession(id)
                .orElseThrow(() -> new NoSuchElementException("Passet finns inte."));
    }

    public List<ClassType> getClassTypes() {
        return types.findClassTypes();
    }

    public  ClassSessionResponse getSessionResponse(Long id) {
        ClassSession pass = getSession(id);
        return ClassSessionResponse.from(pass, getAvailableSpots(pass));
    }

    public List<String> getLevels(LocalDate monday){
        return sessions.findLevels(monday.atStartOfDay(), monday.plusWeeks(1).atStartOfDay());
    }

    public List<ClassSeries> getUpcomingCourses(LocalDateTime from) {
        return courses.findUpcomingCourses(from);
    }

    public List<ClassSession> getCourseSessions(Long courseId) {
        return sessions.findCourseSessions(courseId);
    }

public List<ClassSession> getStudioWeek(LocalDate monday) {
        return sessions.findStudioWeek(monday.atStartOfDay(), monday.plusWeeks(1).atStartOfDay());
}

public List<ClassSession> getCoachWeek(LocalDate monday, Long coachId) {
        return sessions.findCoachWeek(monday.atStartOfDay(), monday.plusWeeks(1).atStartOfDay(), coachId);
}

public long getAvailableSpots(ClassSession pass) {
        Long courseId = pass.getClassSeries() == null ? null : pass.getClassSeries().getId();
        long booked = bookings.countBookings(pass.getId(), courseId, BookingStatus.CONFIRMED);
        return Math.max(0, pass.getMaxParticipants() - booked);
}

    // Föreslår till exempel Reformer när någon skriver refomrer.
    public Optional<String> suggestTrainingName(String search) {
        String text = optionalText(search);
        if (text == null) {
            return Optional.empty();
        }
        String term = text.toLowerCase(Locale.ROOT);
        for (ClassType training : types.findClassTypes()) {
            String name = training.getName().toLowerCase(Locale.ROOT);
            if (isSwappedPair(term, name)) {
                return Optional.of(training.getName());
            }
        }
        return Optional.empty();
    }

    // Kollar om två bokstäver bredvid varandra har bytt plats.
    private boolean isSwappedPair(String term, String name) {
        if (term.length() != name.length() || term.equals(name)) {
            return false;
        }
        for (int i = 0; i < term.length() - 1; i++) {
            String swapped = term.substring(0, i) + term.charAt(i + 1)
                    + term.charAt(i) + term.substring(i + 2);
            if (swapped.equals(name)) {
                return true;
            }
        }
        return false;
    }

    // Tar bort extra mellanslag och gör tom text till null.
    private String optionalText(String text) {
        return text == null || text.isBlank() ? null : text.trim();
    }

    // Gör till exempel Ref till %ref% så att sökningen hittar Reformer.
    private String searchPattern(String search) {
        String text = optionalText(search);
        return text == null ? null : "%" + text.toLowerCase(Locale.ROOT) + "%";
    }
}