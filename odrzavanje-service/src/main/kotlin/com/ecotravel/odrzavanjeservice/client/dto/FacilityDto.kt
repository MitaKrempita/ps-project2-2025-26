package com.ecotravel.odrzavanjeservice.client.dto

import com.fasterxml.jackson.annotation.JsonIgnoreProperties

@JsonIgnoreProperties(ignoreUnknown = true)
data class FacilityDto(
    val id: Int? = null,
    val name: String? = null,
    val extraCost: Double? = null,
    val degraded: Boolean = false
)
