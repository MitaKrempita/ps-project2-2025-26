package com.ecotravel.odrzavanjeservice.client.dto

import com.fasterxml.jackson.annotation.JsonIgnoreProperties

@JsonIgnoreProperties(ignoreUnknown = true)
data class UnitDto(
    val id: Int = 0,
    val name: String? = null,
    val unitType: String? = null,
    val basePricePerNight: Double? = null,
    val facilities: List<FacilityDto> = emptyList(),
    val degraded: Boolean = false
)
