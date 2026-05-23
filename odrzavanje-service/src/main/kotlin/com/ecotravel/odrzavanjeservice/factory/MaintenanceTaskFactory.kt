package com.ecotravel.odrzavanjeservice.factory

import com.ecotravel.odrzavanjeservice.client.dto.UnitDto
import com.ecotravel.odrzavanjeservice.exception.ValidationException
import com.ecotravel.odrzavanjeservice.model.MaintenanceTask
import org.springframework.stereotype.Component

@Component
class MaintenanceTaskFactory(
    creators: List<MaintenanceTaskCreator>
) {

    private val creatorsByType: Map<TaskType, MaintenanceTaskCreator> =
        creators.associateBy { it.type() }

    fun create(type: TaskType, unit: UnitDto): MaintenanceTask {
        val creator = creatorsByType[type]
            ?: throw ValidationException("Nepoznat tip zadatka odrzavanja: $type")
        return creator.create(unit)
    }

    fun requiredSpeciality(type: TaskType): String {
        val creator = creatorsByType[type]
            ?: throw ValidationException("Nepoznat tip zadatka odrzavanja: $type")
        return creator.requiredSpeciality()
    }

    fun supportedTypes(): Set<TaskType> = creatorsByType.keys
}
