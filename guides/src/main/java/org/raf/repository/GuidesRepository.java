package org.raf.repository;

import org.raf.model.Guides;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuidesRepository extends JpaRepository<Guides, Long> {

    List<Guides> findByLastNameContainingIgnoreCase(String lastName);

    List<Guides> findByLanguages_LanguageCode(String code);

    List<Guides> findByRatingGreaterThanEqual(Double rating);
}
