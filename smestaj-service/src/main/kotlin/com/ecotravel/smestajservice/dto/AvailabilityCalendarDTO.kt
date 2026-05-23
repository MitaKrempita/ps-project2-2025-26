package com.ecotravel.smestajservice.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotNull
import java.time.LocalDate

@Schema(description = "Zahtev za blokiranje datuma smestajne jedinice")
data class AvailabilityCreateDTO(

    @field:NotNull(message = "Datum pocetka je obavezan")
    @Schema(description = "Pocetak blokiranog perioda", example = "2026-07-01")
    val startDate: LocalDate,

    @field:NotNull(message = "Datum zavrsetka je obavezan")
    @Schema(description = "Kraj blokiranog perioda", example = "2026-07-10")
    val endDate: LocalDate,

    @Schema(description = "Razlog blokiranja (rezervacija, odrzavanje...)", example = "Rezervacija")
    val reason: String? = null
)

@Schema(description = "Prikaz blokiranog perioda")
data class AvailabilityResponseDTO(
    val id: Int,
    val unitId: Int,
    val unitName: String,
    val startDate: LocalDate,
    val endDate: LocalDate,
    val reason: String?
)
