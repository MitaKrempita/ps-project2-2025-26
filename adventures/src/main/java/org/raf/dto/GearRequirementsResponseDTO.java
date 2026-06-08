package org.raf.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class GearRequirementsResponseDTO {

    private Long id;

    @NotBlank(message = "Naziv opreme je obavezan")
    private String itemName;

    @NotNull(message = "Informacija o obaveznosti opreme mora biti definisana")
    private boolean isMandatory;

    @NotNull(message = "ID avanture kojoj oprema pripada je obavezan")
    private Long adventureId;

    public GearRequirementsResponseDTO(Long id, String itemName, boolean isMandatory, Long adventureId) {
        this.id = id;
        this.itemName = itemName;
        this.isMandatory = isMandatory;
        this.adventureId = adventureId;
    }

    public GearRequirementsResponseDTO() {
    }
}
