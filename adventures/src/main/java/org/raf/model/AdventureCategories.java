package org.raf.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "ADVENTURE_CATEGORIES")
public class AdventureCategories {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @OneToMany(mappedBy = "category")
    @JsonIgnore
    private List<Adventures> adventures;

    private String name;
    private String description;

    public AdventureCategories(Long id, List<Adventures> adventures, String name, String description) {
        this.id = id;
        this.adventures = adventures;
        this.name = name;
        this.description = description;
    }

    public AdventureCategories() {
    }
}
