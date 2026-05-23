package com.ecotravel.odrzavanjeservice.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive

@Schema(description = "Podaci o tipu zadatka odrzavanja")
data class MaintenanceTaskDTO(

    @Schema(description = "ID zadatka", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    val id: Int? = null,

    @field:NotBlank(message = "Naziv zadatka je obavezan")
    @Schema(description = "Naziv zadatka", example = "Generalno ciscenje")
    val name: String,

    @Schema(description = "Opis zadatka", example = "Kompletno ciscenje smestajne jedinice")
    val description: String? = null,

    @field:NotNull(message = "Procenjeno trajanje je obavezno")
    @field:Positive(message = "Trajanje mora biti pozitivno")
    @Schema(description = "Procenjeno trajanje u minutima", example = "120")
    val estimatedDuration: Int
)
