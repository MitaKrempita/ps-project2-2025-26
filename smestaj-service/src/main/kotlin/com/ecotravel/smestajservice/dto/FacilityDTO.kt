package com.ecotravel.smestajservice.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.PositiveOrZero

@Schema(description = "Pogodnost koja moze biti dodeljena smestajnoj jedinici")
data class FacilityDTO(

    @Schema(description = "ID pogodnosti", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    val id: Int? = null,

    @field:NotBlank(message = "Naziv pogodnosti je obavezan")
    @Schema(description = "Naziv pogodnosti", example = "Wi-Fi")
    val name: String,

    @field:PositiveOrZero(message = "Dodatna cena ne moze biti negativna")
    @Schema(description = "Dodatna cena po nocenju za ovu pogodnost", example = "5.0")
    val extraCost: Double
)
