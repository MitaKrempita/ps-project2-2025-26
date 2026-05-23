package com.ecotravel.smestajservice.mapper

import com.ecotravel.smestajservice.dto.AvailabilityCreateDTO
import com.ecotravel.smestajservice.dto.AvailabilityResponseDTO
import com.ecotravel.smestajservice.model.AvailabilityCalendar
import com.ecotravel.smestajservice.model.Unit

object AvailabilityCalendarMapper {

    fun toResponseDTO(entity: AvailabilityCalendar) = AvailabilityResponseDTO(
        id = entity.id!!,
        unitId = entity.unit!!.id!!,
        unitName = entity.unit!!.name!!,
        startDate = entity.startDate!!,
        endDate = entity.endDate!!,
        reason = entity.reason
    )

    fun toEntity(dto: AvailabilityCreateDTO, unit: Unit) = AvailabilityCalendar(
        unit = unit,
        startDate = dto.startDate,
        endDate = dto.endDate,
        reason = dto.reason
    )
}
