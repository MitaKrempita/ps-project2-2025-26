package org.raf.service.impl;

import org.raf.model.Certifications;
import org.raf.repository.CertificationsRepository;
import org.raf.service.CertificationsService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class CertificationsServiceImpl implements CertificationsService {

    private final CertificationsRepository certificationsRepository;

    public CertificationsServiceImpl(CertificationsRepository certificationsRepository) {
        this.certificationsRepository = certificationsRepository;
    }

    public List<Certifications> getExpiringSoon(){
        Date thirtyDaysFromNow = new Date(System.currentTimeMillis() + 2592000000L);
        return certificationsRepository.findByExpiringDateBefore(thirtyDaysFromNow);
    }
}
