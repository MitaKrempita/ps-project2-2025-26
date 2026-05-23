package com.ecotravel.smestajservice.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.Valid
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive

@Schema(description = "Zahtev za kreiranje ili azuriranje smestajne jedinice")
data class UnitCreateDTO(

    @field:NotBlank(message = "Naziv smestajne jedinice je obavezan")
    @Schema(description = "Naziv jedinice", example = "Eko-kuca Fruska Gora")
    val name: String,

    @field:NotBlank(message = "Tip smestaja je obavezan")
    @Schema(description = "Tip smestaja (APARTMENT, CABIN, TENT...)", example = "CABIN")
    val unitType: String,

    @field:NotNull(message = "Bazna cena je obavezna")
    @field:Positive(message = "Bazna cena mora biti veca od nule")
    @Schema(description = "Bazna cena po nocenju u EUR", example = "45.0")
    val basePricePerNight: Double,

    @field:Valid
    @field:NotNull(message = "Adresa je obavezna")
    @Schema(description = "Adresa smestajne jedinice")
    val address: AddressDTO,

    @Schema(description = "Lista ID-jeva pogodnosti koje jedinica poseduje", example = "[1, 3]")
    val facilityIds: List<Int> = emptyList()
)

@Schema(description = "Odgovor sa podacima o smestajnoj jedinici")
data class UnitResponseDTO(

    @Schema(description = "ID smestajne jedinice", example = "1")
    val id: Int,

    @Schema(description = "Naziv jedinice", example = "Eko-kuca Fruska Gora")
    val name: String,

    @Schema(description = "Tip smestaja", example = "CABIN")
    val unitType: String,

    @Schema(description = "Bazna cena po nocenju u EUR", example = "45.0")
    val basePricePerNight: Double,

    @Schema(description = "Adresa smestajne jedinice")
    val address: AddressDTO,

    @Schema(description = "Pogodnosti koje jedinica poseduje")
    val facilities: List<FacilityDTO> = emptyList(),

    @Schema(description = "Cenovni rangovi za razlicite periode")
    val priceTiers: List<PriceTierResponseDTO> = emptyList()
)
