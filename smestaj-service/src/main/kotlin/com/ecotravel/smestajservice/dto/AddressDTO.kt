package com.ecotravel.smestajservice.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

@Schema(description = "Podaci o adresi smestajne jedinice")
data class AddressDTO(

    @Schema(description = "ID adrese", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    val id: Int? = null,

    @field:NotBlank(message = "Grad je obavezan")
    @Schema(description = "Naziv grada", example = "Novi Sad")
    val city: String,

    @field:NotBlank(message = "Postanski broj je obavezan")
    @field:Size(min = 4, max = 10, message = "Postanski broj mora imati izmedju 4 i 10 karaktera")
    @Schema(description = "Postanski broj", example = "21000")
    val zipCode: String,

    @field:NotBlank(message = "Ulica i broj su obavezni")
    @Schema(description = "Ulica i broj", example = "Bulevar Oslobodjenja 50")
    val streetAddress: String
)
