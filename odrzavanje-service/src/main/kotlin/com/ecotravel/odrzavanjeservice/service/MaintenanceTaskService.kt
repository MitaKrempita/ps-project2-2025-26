package com.ecotravel.odrzavanjeservice.service

import com.ecotravel.odrzavanjeservice.dto.MaintenanceTaskDTO
import com.ecotravel.odrzavanjeservice.exception.ResourceNotFoundException
import com.ecotravel.odrzavanjeservice.mapper.MaintenanceTaskMapper
import com.ecotravel.odrzavanjeservice.repository.MaintenanceTaskRepository
import org.springframework.stereotype.Service

@Service
class MaintenanceTaskService(
    private val maintenanceTaskRepository: MaintenanceTaskRepository
) {

    fun getAllTasks(): List<MaintenanceTaskDTO> =
        maintenanceTaskRepository.findAll().map { MaintenanceTaskMapper.toDTO(it) }

    fun getTaskById(id: Int): MaintenanceTaskDTO {
        val task = maintenanceTaskRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Zadatak odrzavanja sa ID $id ne postoji") }
        return MaintenanceTaskMapper.toDTO(task)
    }

    fun createTask(dto: MaintenanceTaskDTO): MaintenanceTaskDTO {
        val entity = MaintenanceTaskMapper.toEntity(dto)
        val saved = maintenanceTaskRepository.save(entity)
        return MaintenanceTaskMapper.toDTO(saved)
    }

    fun updateTask(id: Int, dto: MaintenanceTaskDTO): MaintenanceTaskDTO {
        val existing = maintenanceTaskRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Zadatak odrzavanja sa ID $id ne postoji") }

        existing.name = dto.name
        existing.description = dto.description
        existing.estimatedDuration = dto.estimatedDuration

        val saved = maintenanceTaskRepository.save(existing)
        return MaintenanceTaskMapper.toDTO(saved)
    }

    fun deleteTask(id: Int) {
        if (!maintenanceTaskRepository.existsById(id)) {
            throw ResourceNotFoundException("Zadatak odrzavanja sa ID $id ne postoji")
        }
        maintenanceTaskRepository.deleteById(id)
    }
}
