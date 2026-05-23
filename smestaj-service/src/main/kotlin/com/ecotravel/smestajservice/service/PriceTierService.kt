package com.ecotravel.smestajservice.service

import com.ecotravel.smestajservice.dto.PriceTierCreateDTO
import com.ecotravel.smestajservice.dto.PriceTierResponseDTO
import com.ecotravel.smestajservice.exception.BadRequestException
import com.ecotravel.smestajservice.exception.ResourceNotFoundException
import com.ecotravel.smestajservice.mapper.PriceTierMapper
import com.ecotravel.smestajservice.repository.PriceTierRepository
import com.ecotravel.smestajservice.repository.UnitRepository
import org.springframework.stereotype.Service

@Service
class PriceTierService(
    private val priceTierRepository: PriceTierRepository,
    private val unitRepository: UnitRepository
) {

    fun getTiersByUnit(unitId: Int): List<PriceTierResponseDTO> {
        if (!unitRepository.existsById(unitId)) {
            throw ResourceNotFoundException("Smestajna jedinica sa ID $unitId ne postoji")
        }
        return priceTierRepository.findByUnitId(unitId)
            .map { PriceTierMapper.toResponseDTO(it) }
    }

    fun createTier(unitId: Int, dto: PriceTierCreateDTO): PriceTierResponseDTO {
        val unit = unitRepository.findById(unitId)
            .orElseThrow { ResourceNotFoundException("Smestajna jedinica sa ID $unitId ne postoji") }

        if (dto.endDate.isBefore(dto.startDate)) {
            throw BadRequestException("Datum zavrsetka ne moze biti pre datuma pocetka")
        }

        val tier = PriceTierMapper.toEntity(dto, unit)
        val saved = priceTierRepository.save(tier)
        return PriceTierMapper.toResponseDTO(saved)
    }

    fun deleteTier(id: Int) {
        if (!priceTierRepository.existsById(id)) {
            throw ResourceNotFoundException("Cenovni rang sa ID $id ne postoji")
        }
        priceTierRepository.deleteById(id)
    }
}
