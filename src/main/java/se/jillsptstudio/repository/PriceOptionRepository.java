package se.jillsptstudio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import se.jillsptstudio.entity.PriceOption;

import java.util.List;

/**
 * Hämtar aktiva prisalternativ till prislistan, med det billigaste först.
 */

public interface PriceOptionRepository extends JpaRepository<PriceOption, Long> {

    @Query("SELECT price FROM PriceOption price WHERE price.active = true ORDER BY price.price")
    List<PriceOption> findprises();
}
