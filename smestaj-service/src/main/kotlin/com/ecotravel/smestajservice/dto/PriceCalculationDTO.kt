package com.ecotravel.smestajservice.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDate

@Schema(description = "Rezultat kalkulacije cene boravka")
data class PriceCalculationDTO(

    @Schema(description = "Naziv smestajne jedinice")
    val unitName: String,

    @Schema(description = "Pocetak boravka")
    val checkIn: LocalDate,

    @Schema(description = "Kraj boravka")
    val checkOut: LocalDate,

    @Schema(description = "Broj nocenja")
    val nights: Long,

    @Schema(description = "Bazna cena po nocenju")
    val basePricePerNight: Double,

    @Schema(description = "Prosecni sezonski multiplikator za period")
    val averageMultiplier: Double,

    @Schema(description = "Ukupni dodatak za pogodnosti po nocenju")
    val facilitiesExtraCost: Double,

    @Schema(description = "Ukupna cena boravka")
    val totalPrice: Double
)
