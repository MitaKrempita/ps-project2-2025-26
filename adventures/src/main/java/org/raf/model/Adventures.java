package org.raf.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "ADVENTURES")
public class Adventures {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private AdventureCategories category;

    private String title;
    private String description;
    private String difficultyLevel;
    private double basePrice;

    @OneToMany(mappedBy = "adventure")
    @JsonIgnore
    private List<GearRequirements> gearRequirements;

    @OneToMany(mappedBy = "adventure")
    @JsonIgnore
    private List<TimeSlots> timeSlots;

    @OneToMany(mappedBy = "adventure")
    @JsonIgnore
    private List<AdventureReviews> reviews;

    private Long guideId;
}
