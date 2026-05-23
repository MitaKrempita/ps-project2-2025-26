package com.ecotravel.odrzavanjeservice.factory

import com.ecotravel.odrzavanjeservice.client.dto.UnitDto
import com.ecotravel.odrzavanjeservice.model.MaintenanceTask
import org.springframework.stereotype.Component

@Component
class CleaningTaskCreator : MaintenanceTaskCreator {

    override fun type() = TaskType.CLEANING

    override fun requiredSpeciality() = "HIGIJENICAR"

    override fun create(unit: UnitDto): MaintenanceTask {
        val baseMinutes = when (unit.unitType?.uppercase()) {
            "CABIN" -> 120
            "APARTMENT" -> 90
            "TENT" -> 45
            else -> 60
        }
        return MaintenanceTask(
            name = "Ciscenje jedinice ${unit.name ?: unit.id}",
            description = "Standardno ciscenje i priprema jedinice",
            estimatedDuration = baseMinutes
        )
    }
}
