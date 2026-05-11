package org.raf.repository;

import org.raf.model.AdventureCategories;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdventureCategoriesRepository extends JpaRepository<AdventureCategories, Long> {

    Optional<AdventureCategories> findByName(String name);
}
