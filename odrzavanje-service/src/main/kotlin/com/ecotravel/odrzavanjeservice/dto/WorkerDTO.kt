package com.ecotravel.odrzavanjeservice.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank

@Schema(description = "Podaci o radniku odrzavanja")
data class WorkerDTO(

    @Schema(description = "ID radnika", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    val id: Int? = null,

    @field:NotBlank(message = "Ime je obavezno")
    @Schema(description = "Ime radnika", example = "Marko")
    val firstName: String,

    @field:NotBlank(message = "Prezime je obavezno")
    @Schema(description = "Prezime radnika", example = "Petrovic")
    val lastName: String,

    @field:NotBlank(message = "Telefon je obavezan")
    @Schema(description = "Kontakt telefon", example = "+381641234567")
    val phone: String,

    @field:NotBlank(message = "Specijalnost je obavezna")
    @Schema(description = "Specijalnost (HIGIJENICAR, ELEKTRICAR, VODOINSTALATER, GENERAL)", example = "ELEKTRICAR")
    val speciality: String
)
