package org.raf.service;

import org.raf.model.Certifications;

import java.util.List;

public interface CertificationsService {

    List<Certifications> getExpiringSoon();
}
