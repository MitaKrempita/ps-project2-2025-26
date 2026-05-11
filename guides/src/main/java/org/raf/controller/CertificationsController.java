package org.raf.controller;

import org.raf.model.Certifications;
import org.raf.service.CertificationsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/certifications")
public class CertificationsController {

    @Autowired
    private CertificationsService certificationsService;

    @GetMapping("/expired")
    public List<Certifications> getExpiringSoon() {
        return certificationsService.getExpiringSoon();
    }
}
