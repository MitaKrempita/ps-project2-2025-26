package org.raf.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ShowGuideProfileResponseDTO {

    @NotBlank(message = "Ime vodiča je obavezno")
    private String firstName;

    @NotBlank(message = "Prezime vodiča je obavezno")
    private String lastName;
    private String bio;

    @NotNull(message = "Rejting je obavezan")
    @DecimalMin(value = "0.0", message = "Rejting ne može biti manji od 0.0")
    @DecimalMax(value = "5.0", message = "Rejting ne može biti veći od 5.0")
    private Double rating;

    public ShowGuideProfileResponseDTO(String firstName, String lastName, String bio, Double rating) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.bio = bio;
        this.rating = rating;
    }

    public ShowGuideProfileResponseDTO() {
    }
}
