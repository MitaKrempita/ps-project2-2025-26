package org.raf.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ShowGuideStatsResponseDTO {

    @NotBlank(message = "Puno ime ne sme biti prazno")
    private String fullName;

    @Min(value = 0, message = "Broj aktivnih sertifikata ne može biti negativan")
    private int activeCertificationsCount;

    @PositiveOrZero(message = "Broj jezika ne može biti negativan")
    private int languagesCount;

    @DecimalMin(value = "0.0")
    @DecimalMax(value = "5.0", message = "Prosečan rejting ne može preći 5.0")
    private Double averageRating;

    public ShowGuideStatsResponseDTO(String fullName, int activeCertificationsCount, int languagesCount, Double averageRating) {
        this.fullName = fullName;
        this.activeCertificationsCount = activeCertificationsCount;
        this.languagesCount = languagesCount;
        this.averageRating = averageRating;
    }

    public ShowGuideStatsResponseDTO() {
    }
}
