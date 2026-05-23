package com.ecotravel.odrzavanjeservice.service

import com.ecotravel.odrzavanjeservice.dto.MaintenanceLogResponseDTO
import com.ecotravel.odrzavanjeservice.mapper.MaintenanceLogMapper
import com.ecotravel.odrzavanjeservice.repository.MaintenanceLogRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class MaintenanceLogService(
    private val maintenanceLogRepository: MaintenanceLogRepository
) {

    fun getAllLogs(): List<MaintenanceLogResponseDTO> =
        maintenanceLogRepository.findAll().map { MaintenanceLogMapper.toResponseDTO(it) }

    fun getLogsByUnit(unitId: Int): List<MaintenanceLogResponseDTO> =
        maintenanceLogRepository.findByUnitId(unitId)
            .map { MaintenanceLogMapper.toResponseDTO(it) }
}
