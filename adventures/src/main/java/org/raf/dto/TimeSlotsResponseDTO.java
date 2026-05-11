package org.raf.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TimeSlotsResponseDTO {

    private Long id;

    @NotNull(message = "Vreme početka je obavezno")
    @Future(message = "Termin ne može biti u prošlosti")
    private LocalDateTime startTime;

    @NotBlank(message = "Naslov avanture mora biti prikazan")
    private String adventureTitle;

    @Min(value = 1, message = "Minimalan broj učesnika je 1")
    @Max(value = 100, message = "Maksimalan broj učesnika je 100")
    private int maxParticipants;

    @Min(value = 0, message = "Trenutna popunjenost ne može biti negativna")
    private int currentOccupancy;

    @DecimalMin(value = "0.0")
    @DecimalMax(value = "100.0", message = "Procenat popunjenosti ne može preći 100%")
    private double occupancyPercentage;

    @Min(value = 0, message = "Broj slobodnih mesta ne može biti negativan")
    private int freeSpots;

    public TimeSlotsResponseDTO(Long id, LocalDateTime startTime, int maxParticipants, int currentOccupancy, double occupancyPercentage, int freeSpots) {
        this.id = id;
        this.startTime = startTime;
        this.maxParticipants = maxParticipants;
        this.currentOccupancy = currentOccupancy;
        this.occupancyPercentage = occupancyPercentage;
        this.freeSpots = freeSpots;
    }

    public TimeSlotsResponseDTO() {
    }
}
