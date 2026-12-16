package se.jillsptstudio.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import se.jillsptstudio.entity.ClassSession;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@Sql("/class-sessions-test.sql")
class ClassSessionRepositoryTest {

    @Autowired
    private ClassSessionRepository classSessionRepository;

    @Test
    void findsReformerSessionInWeek() {
        LocalDateTime monday = LocalDateTime.of(2027, 1, 11, 0, 0);
        LocalDateTime nextMonday = monday.plusWeeks(1);

        List<ClassSession> passes = classSessionRepository.findWeekSessions(
                monday, nextMonday, null, null, null, "%reformer%"
        );

        assertEquals(1, passes.size());

        ClassSession pass = passes.get(0);
        assertEquals("Reformer", pass.getClassType().getName());
        assertEquals(LocalDateTime.of(2027, 1, 14, 17, 0), pass.getStartTime());
    }
}