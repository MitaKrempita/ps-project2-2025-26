package com.ecotravel.odrzavanjeservice.factory

import com.ecotravel.odrzavanjeservice.client.dto.UnitDto
import com.ecotravel.odrzavanjeservice.model.MaintenanceTask
import org.springframework.stereotype.Component

@Component
class RepairTaskCreator : MaintenanceTaskCreator {

    override fun type() = TaskType.REPAIR

    override fun requiredSpeciality() = "VODOINSTALATER"

    override fun create(unit: UnitDto): MaintenanceTask {
        return MaintenanceTask(
            name = "Popravka: ${unit.name ?: "jedinica ${unit.id}"}",
            description = "Generalna popravka i zamena neispravnih elemenata",
            estimatedDuration = 180
        )
    }
}
