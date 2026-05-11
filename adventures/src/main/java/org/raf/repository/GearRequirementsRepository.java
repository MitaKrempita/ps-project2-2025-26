package org.raf.repository;

import org.raf.model.GearRequirements;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GearRequirementsRepository extends JpaRepository<GearRequirements, Long> {

    List<GearRequirements> findByAdventure_IdAndIsMandatoryTrue(Long adventureId);
}
