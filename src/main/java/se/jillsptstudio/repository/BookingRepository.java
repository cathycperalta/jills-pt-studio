package se.jillsptstudio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import se.jillsptstudio.entity.Booking;
import se.jillsptstudio.enums.BookingStatus;

import java.util.List;
import java.util.Optional;

/**
 * Hämtar kundens egna bokningar och hittar en bokning för ett pass eller en hel kurs.
 * Hämtar deltagarlistan till personalvyn.
 * Räknar bekräftade bokningar så att vi kan visa hur många platser som finns kvar.
 */

public interface BookingRepository extends JpaRepository<Booking, Long> {


@Query("SELECT booking FROM Booking booking WHERE booking.userProfile.id = :userId " +
            "ORDER BY booking.bookedAt DESC")
List<Booking> findMyBookings(@Param("userId") Long userId);


 @Query("SELECT booking FROM Booking booking WHERE booking.id = :id AND booking.userProfile.id = :userId")
    Optional<Booking> findMyBooking(@Param("id") Long id, @Param("userId") Long userId);


    @Query("""
        SELECT booking FROM Booking booking
        WHERE booking.userProfile.id = :userId AND booking.classSession.id = :sessionId
        """)
Optional<Booking> findSessionBooking(@Param("userId") Long userId, @Param("sessionId") Long sessionId);

@Query("""
            SELECT booking FROM Booking booking
            WHERE booking.userProfile.id = :userId AND booking.classSeries.id = :seriesId
            """)
Optional<Booking> findCourseBooking(@Param("userId") Long userId, @Param("seriesId") Long seriesId);

@Query("""
            SELECT booking FROM Booking booking
            LEFT JOIN booking.classSession pass
            LEFT JOIN booking.classSeries course
            WHERE booking.status = :status
              AND (pass.id = :sessionId OR course.id = :seriesId)
            ORDER BY booking.bookedAt
            """)
List<Booking> findParticipants(
        @Param("sessionId") Long sessionId,
        @Param("seriesId") Long seriesId,
        @Param("status") BookingStatus status);

@Query("""
            SELECT COUNT(booking) FROM Booking booking
            LEFT JOIN booking.classSession pass
            LEFT JOIN booking.classSeries course
            WHERE booking.status = :status
              AND (pass.id = :sessionId OR course.id = :seriesId)
            """)
long countBookings(
        @Param("sessionId") Long sessionId,
        @Param("seriesId") Long seriesId,
        @Param("status") BookingStatus status);

}