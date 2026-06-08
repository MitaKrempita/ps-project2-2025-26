package org.raf.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.util.Set;

@Entity
@Data
public class Languages {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToMany(mappedBy = "languages")
    @JsonIgnore
    private Set<Guides> guides;

    private String languageName;
    private String languageCode;

    public Languages(Long id, Set<Guides> guides, String languageName, String languageCode) {
        this.id = id;
        this.guides = guides;
        this.languageName = languageName;
        this.languageCode = languageCode;
    }

    public Languages() {
    }
}
