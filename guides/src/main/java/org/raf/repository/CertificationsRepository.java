package org.raf.repository;

import org.raf.model.Certifications;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface CertificationsRepository extends JpaRepository<Certifications, Long> {

    List<Certifications> findByGuideId(Long guideId);

    List<Certifications> findByExpiringDateBefore(Date date);
}
