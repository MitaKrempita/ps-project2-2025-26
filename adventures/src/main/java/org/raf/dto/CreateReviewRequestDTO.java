package org.raf.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateReviewRequestDTO {

    @NotNull(message = "Ocena je obavezna")
    @Min(value = 1, message = "Minimalna ocena je 1")
    @Max(value = 5, message = "Maksimalna ocena je 5")
    private int rating;

    @NotBlank(message = "Komentar ne sme biti prazan")
    private String comment;

    @NotNull(message = "ID avanture je obavezan")
    private Long adventureId;

    public CreateReviewRequestDTO(int rating, String comment, Long adventureId) {
        this.rating = rating;
        this.comment = comment;
        this.adventureId = adventureId;
    }

    public CreateReviewRequestDTO() {
    }
}
