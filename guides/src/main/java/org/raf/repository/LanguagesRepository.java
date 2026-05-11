package org.raf.repository;

import org.raf.model.Languages;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LanguagesRepository extends JpaRepository<Languages, Long> {

    List<Languages> findByLanguageCode(String code);
}
