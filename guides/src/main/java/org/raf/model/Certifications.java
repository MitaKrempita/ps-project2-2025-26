package org.raf.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class Certifications {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne
    @JoinColumn(name = "guide_id")
    private Guides guide;

    private String name;
    private String issuingBody;
    private Date expiringDate;

    public Certifications(Long id, Guides guide, String name, String issuingBody, Date expiringDate) {
        this.id = id;
        this.guide = guide;
        this.name = name;
        this.issuingBody = issuingBody;
        this.expiringDate = expiringDate;
    }

    public Certifications() {
    }
}
