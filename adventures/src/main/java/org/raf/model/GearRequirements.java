package org.raf.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "GEAR_REQUIREMENTS")
public class GearRequirements {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne
    @JoinColumn(name = "adventure_id")
    @JsonIgnore
    private Adventures adventure;

    private String itemName;
    private boolean isMandatory;

    public GearRequirements(Long id, Adventures adventure, String itemName, boolean isMandatory) {
        this.id = id;
        this.adventure = adventure;
        this.itemName = itemName;
        this.isMandatory = isMandatory;
    }

    public GearRequirements() {
    }
}
