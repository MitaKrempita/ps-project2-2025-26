package org.raf.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "TIME_SLOTS")
public class TimeSlots {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne
    @JoinColumn(name = "adventure_id")
    @JsonIgnore
    private Adventures adventure;

    //@Column(name = "guide_id")
    private Long guideId;

    @Column(name = "start_time")
    private LocalDateTime startDate;

    @Column(name = "end_time")
    private LocalDateTime endDate;
    private int maxParticipants;
    private int currentOccupancy;

    public TimeSlots(Long id, Adventures adventure, Long guideId, LocalDateTime startDate, LocalDateTime endDate, int maxParticipants, int currentOccupancy) {
        this.id = id;
        this.adventure = adventure;
        this.guideId = guideId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.maxParticipants = maxParticipants;
        this.currentOccupancy = currentOccupancy;
    }

    public TimeSlots() {
    }
}
