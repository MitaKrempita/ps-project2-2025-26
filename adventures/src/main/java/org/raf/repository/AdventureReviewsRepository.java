package org.raf.repository;

import org.raf.model.AdventureReviews;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdventureReviewsRepository extends JpaRepository<AdventureReviews, Long> {

    List<AdventureReviews> findByAdventureId(Long adventureId);

}
