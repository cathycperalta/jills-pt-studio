package se.jillsptstudio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.jillsptstudio.entity.ClassSession;
import se.jillsptstudio.entity.ClassType;

import java.util.List;
import java.util.Optional;

public interface ClassTypeRepository extends JpaRepository<ClassType, Long> {

    @Query("SELECT training FROM ClassType training WHERE training.active = true ORDER BY training.name")
    List<ClassType> findClassTypes();

    @Query("SELECT training FROM ClassType training WHERE LOWER(training.name) = LOWER(:name)")
    Optional<ClassType> findClassType(@Param("name") String name);
}
