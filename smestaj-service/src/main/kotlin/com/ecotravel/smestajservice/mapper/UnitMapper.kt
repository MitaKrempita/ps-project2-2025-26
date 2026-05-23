package com.ecotravel.smestajservice.mapper

import com.ecotravel.smestajservice.dto.UnitCreateDTO
import com.ecotravel.smestajservice.dto.UnitResponseDTO
import com.ecotravel.smestajservice.model.Facility
import com.ecotravel.smestajservice.model.Unit

object UnitMapper {

    fun toResponseDTO(unit: Unit) = UnitResponseDTO(
        id = unit.id!!,
        name = unit.name!!,
        unitType = unit.unitType!!,
        basePricePerNight = unit.basePricePerNight!!,
        address = AddressMapper.toDTO(unit.address!!),
        facilities = unit.facilities.map { FacilityMapper.toDTO(it) },
        priceTiers = unit.priceTiers.map { PriceTierMapper.toResponseDTO(it) }
    )

    fun toEntity(dto: UnitCreateDTO, facilities: MutableSet<Facility>) = Unit(
        name = dto.name,
        unitType = dto.unitType,
        basePricePerNight = dto.basePricePerNight,
        address = AddressMapper.toEntity(dto.address),
        facilities = facilities
    )
}
