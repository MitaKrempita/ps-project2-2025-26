package com.ecotravel.odrzavanjeservice.mapper

import com.ecotravel.odrzavanjeservice.dto.MaintenanceTaskDTO
import com.ecotravel.odrzavanjeservice.model.MaintenanceTask

object MaintenanceTaskMapper {

    fun toDTO(task: MaintenanceTask) = MaintenanceTaskDTO(
        id = task.id,
        name = task.name!!,
        description = task.description,
        estimatedDuration = task.estimatedDuration!!
    )

    fun toEntity(dto: MaintenanceTaskDTO) = MaintenanceTask(
        id = dto.id,
        name = dto.name,
        description = dto.description,
        estimatedDuration = dto.estimatedDuration
    )
}
