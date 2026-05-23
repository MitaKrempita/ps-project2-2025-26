package com.ecotravel.odrzavanjeservice.factory

import com.ecotravel.odrzavanjeservice.client.dto.UnitDto
import com.ecotravel.odrzavanjeservice.model.MaintenanceTask
import org.springframework.stereotype.Component

@Component
class InspectionTaskCreator : MaintenanceTaskCreator {

    override fun type() = TaskType.INSPECTION

    override fun requiredSpeciality() = "ELEKTRICAR"

    override fun create(unit: UnitDto): MaintenanceTask {
        val facilityCount = unit.facilities.size
        val extra = facilityCount * 10
        return MaintenanceTask(
            name = "Inspekcija jedinice ${unit.name ?: unit.id}",
            description = "Provera ispravnosti ${facilityCount} pogodnosti i stanja jedinice",
            estimatedDuration = 60 + extra
        )
    }
}
