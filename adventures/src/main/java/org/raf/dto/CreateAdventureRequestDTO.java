package org.raf.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CreateAdventureRequestDTO {

    @NotBlank(message = "Naslov avanture je obavezan")
    private String title;

    @NotNull(message = "Cena mora biti uneta")
    @Positive(message = "Cena mora biti veća od nule")
    private double basePrice;

    @NotBlank(message = "Opis ne sme biti prazan")
    private String description;

    @NotBlank(message = "Nivo težine mora biti izabran")
    @Pattern(regexp = "^(EASY|MEDIUM|HARD)$", message = "Težina može biti: EASY, MEDIUM ili HARD")
    private String difficultyLevel;

    private Long categoryId;

    public CreateAdventureRequestDTO(String title, double basePrice, String description, String difficultyLevel, Long categoryId) {
        this.title = title;
        this.basePrice = basePrice;
        this.description = description;
        this.difficultyLevel = difficultyLevel;
        this.categoryId = categoryId;
    }

    public CreateAdventureRequestDTO() {
    }
}
