package org.raf.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import org.raf.model.TimeSlots;

import java.util.List;

@Data
public class AdventureDetailResponseDTO {

    @NotBlank(message = "Naslov ne sme biti prazan")
    private String title;

    @NotBlank(message = "Opis je obavezan")
    private String description;

    @NotNull(message = "Cena mora biti definisana")
    @Positive(message = "Cena mora biti veća od nule")
    private Double price;

    @NotEmpty(message = "Mora postojati barem jedan dostupan termin")
    private List<TimeSlotsResponseDTO> availableSlots;

    public AdventureDetailResponseDTO(String title, String description, Double price, List<TimeSlotsResponseDTO> availableSlots) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.availableSlots = availableSlots;
    }

    public AdventureDetailResponseDTO() {
    }
}
