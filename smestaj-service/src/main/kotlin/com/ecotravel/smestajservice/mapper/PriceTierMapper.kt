package com.ecotravel.smestajservice.mapper

import com.ecotravel.smestajservice.dto.PriceTierCreateDTO
import com.ecotravel.smestajservice.dto.PriceTierResponseDTO
import com.ecotravel.smestajservice.model.PriceTier
import com.ecotravel.smestajservice.model.Unit

object PriceTierMapper {

    fun toResponseDTO(tier: PriceTier) = PriceTierResponseDTO(
        id = tier.id!!,
        name = tier.name!!,
        multiplier = tier.multiplier!!,
        startDate = tier.startDate!!,
        endDate = tier.endDate!!
    )

    fun toEntity(dto: PriceTierCreateDTO, unit: Unit) = PriceTier(
        name = dto.name,
        multiplier = dto.multiplier,
        startDate = dto.startDate,
        endDate = dto.endDate,
        unit = unit
    )
}
