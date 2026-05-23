package com.ecotravel.smestajservice.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import java.time.LocalDate

@Schema(description = "Cenovni rang za odredjeni period")
data class PriceTierCreateDTO(

    @field:NotBlank(message = "Naziv cenovnog ranga je obavezan")
    @Schema(description = "Naziv ranga (npr. Letnja sezona)", example = "Letnja sezona")
    val name: String,

    @field:NotNull(message = "Multiplikator je obavezan")
    @field:Positive(message = "Multiplikator mora biti pozitivan")
    @Schema(description = "Multiplikator koji se primenjuje na baznu cenu", example = "1.5")
    val multiplier: Double,

    @field:NotNull(message = "Datum pocetka je obavezan")
    @Schema(description = "Pocetak perioda", example = "2026-06-01")
    val startDate: LocalDate,

    @field:NotNull(message = "Datum zavrsetka je obavezan")
    @Schema(description = "Kraj perioda", example = "2026-08-31")
    val endDate: LocalDate
)

@Schema(description = "Prikaz cenovnog ranga")
data class PriceTierResponseDTO(
    val id: Int,
    val name: String,
    val multiplier: Double,
    val startDate: LocalDate,
    val endDate: LocalDate
)
