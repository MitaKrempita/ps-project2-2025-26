package org.raf.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Entity
@Data
public class Guides {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    private String firstName;
    private String lastName;
    private String bio;
    private Double rating;

    @OneToMany(mappedBy = "guide", cascade = CascadeType.ALL)
    private List<Certifications> certifications;

    @ManyToMany
    @JoinTable(
            name = "guide_languages", joinColumns = @JoinColumn(name = "guide_id"), inverseJoinColumns = @JoinColumn(name = "language_id")
    ) private Set<Languages> languages;

    public Guides(Long id, String firstName, String lastName, String bio, Double rating, List<Certifications> certifications, Set<Languages> languages) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.bio = bio;
        this.rating = rating;
        this.certifications = certifications;
        this.languages = languages;
    }

    public Guides() {
    }
}
