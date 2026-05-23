package com.ecotravel.smestajservice.service

import com.ecotravel.smestajservice.dto.AvailabilityCreateDTO
import com.ecotravel.smestajservice.dto.AvailabilityResponseDTO
import com.ecotravel.smestajservice.exception.BadRequestException
import com.ecotravel.smestajservice.exception.ResourceNotFoundException
import com.ecotravel.smestajservice.mapper.AvailabilityCalendarMapper
import com.ecotravel.smestajservice.repository.AvailabilityCalendarRepository
import com.ecotravel.smestajservice.repository.UnitRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class AvailabilityCalendarService(
    private val availabilityRepository: AvailabilityCalendarRepository,
    private val unitRepository: UnitRepository
) {

    fun getByUnitId(unitId: Int): List<AvailabilityResponseDTO> {
        if (!unitRepository.existsById(unitId)) {
            throw ResourceNotFoundException("Smestajna jedinica sa ID $unitId ne postoji")
        }
        return availabilityRepository.findByUnitId(unitId)
            .map { AvailabilityCalendarMapper.toResponseDTO(it) }
    }

    fun blockDates(unitId: Int, dto: AvailabilityCreateDTO): AvailabilityResponseDTO {
        val unit = unitRepository.findById(unitId)
            .orElseThrow { ResourceNotFoundException("Smestajna jedinica sa ID $unitId ne postoji") }

        if (dto.endDate.isBefore(dto.startDate)) {
            throw BadRequestException("Datum zavrsetka ne moze biti pre datuma pocetka")
        }

        val overlapping = availabilityRepository.findOverlapping(unitId, dto.startDate, dto.endDate)
        if (overlapping.isNotEmpty()) {
            throw BadRequestException("Zadati period se preklapa sa vec blokiranim datumima")
        }

        val entity = AvailabilityCalendarMapper.toEntity(dto, unit)
        val saved = availabilityRepository.save(entity)
        return AvailabilityCalendarMapper.toResponseDTO(saved)
    }

    fun unblockDates(id: Int) {
        if (!availabilityRepository.existsById(id)) {
            throw ResourceNotFoundException("Blokirani period sa ID $id ne postoji")
        }
        availabilityRepository.deleteById(id)
    }
}
