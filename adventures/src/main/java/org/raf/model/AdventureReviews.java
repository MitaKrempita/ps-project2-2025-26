package org.raf.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.validation.beanvalidation.SpringValidatorAdapter;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "ADVENTURE_REVIEWS")
public class AdventureReviews {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne
    @JoinColumn(name = "adventure_id")
    @JsonIgnore
    private Adventures adventure;

    private int rating;
    private String comment;
    private LocalDateTime createdAt = LocalDateTime.now();

    public AdventureReviews(Long id, Adventures adventure, int rating, String comment, LocalDateTime createdAt) {
        this.id = id;
        this.adventure = adventure;
        this.rating = rating;
        this.comment = comment;
        this.createdAt = createdAt;
    }

    public AdventureReviews() {
    }
}
