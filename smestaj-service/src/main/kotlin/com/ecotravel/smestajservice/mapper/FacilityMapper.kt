package com.ecotravel.smestajservice.mapper

import com.ecotravel.smestajservice.dto.FacilityDTO
import com.ecotravel.smestajservice.model.Facility

object FacilityMapper {

    fun toDTO(facility: Facility) = FacilityDTO(
        id = facility.id,
        name = facility.name!!,
        extraCost = facility.extraCost!!
    )

    fun toEntity(dto: FacilityDTO) = Facility(
        id = dto.id,
        name = dto.name,
        extraCost = dto.extraCost
    )
}
