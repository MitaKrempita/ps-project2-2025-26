package com.ecotravel.smestajservice.service

import com.ecotravel.smestajservice.dto.FacilityDTO
import com.ecotravel.smestajservice.exception.ResourceNotFoundException
import com.ecotravel.smestajservice.mapper.FacilityMapper
import com.ecotravel.smestajservice.repository.FacilityRepository
import org.springframework.stereotype.Service

@Service
class FacilityService(
    private val facilityRepository: FacilityRepository
) {

    fun getAllFacilities(): List<FacilityDTO> =
        facilityRepository.findAll().map { FacilityMapper.toDTO(it) }

    fun getFacilityById(id: Int): FacilityDTO {
        val facility = facilityRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Pogodnost sa ID $id ne postoji") }
        return FacilityMapper.toDTO(facility)
    }

    fun createFacility(dto: FacilityDTO): FacilityDTO {
        val entity = FacilityMapper.toEntity(dto)
        val saved = facilityRepository.save(entity)
        return FacilityMapper.toDTO(saved)
    }

    fun updateFacility(id: Int, dto: FacilityDTO): FacilityDTO {
        val existing = facilityRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Pogodnost sa ID $id ne postoji") }

        existing.name = dto.name
        existing.extraCost = dto.extraCost

        val saved = facilityRepository.save(existing)
        return FacilityMapper.toDTO(saved)
    }

    fun deleteFacility(id: Int) {
        if (!facilityRepository.existsById(id)) {
            throw ResourceNotFoundException("Pogodnost sa ID $id ne postoji")
        }
        facilityRepository.deleteById(id)
    }
}
