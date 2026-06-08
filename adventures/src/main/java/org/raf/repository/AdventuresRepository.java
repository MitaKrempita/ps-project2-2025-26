package org.raf.repository;

import feign.Param;
import org.raf.model.Adventures;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdventuresRepository extends JpaRepository<Adventures, Long> {

    List<Adventures> findByGuideId(Long guideId);

    List<Adventures> findByDifficultyLevel(String difficultyLevel);

    List<Adventures> findByBasePriceLessThan(double price);

    @Query("SELECT AVG(r.rating) FROM AdventureReviews r WHERE r.adventure.id = :advId")
    Double getAverageRatingForAdventure(@Param("advId") Long advId);

    @Query("SELECT a FROM Adventures a WHERE a.basePrice BETWEEN :min AND :max AND a.difficultyLevel = :diff")
    List<Adventures> findByPriceRangeAndDifficulty(@Param("min") Double min, @Param("max") Double max, @Param("diff") String diff);
}
