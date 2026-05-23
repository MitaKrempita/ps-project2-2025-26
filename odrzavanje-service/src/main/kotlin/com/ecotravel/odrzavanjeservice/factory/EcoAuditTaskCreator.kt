package com.ecotravel.odrzavanjeservice.factory

import com.ecotravel.odrzavanjeservice.client.dto.UnitDto
import com.ecotravel.odrzavanjeservice.model.MaintenanceTask
import org.springframework.stereotype.Component

@Component
class EcoAuditTaskCreator : MaintenanceTaskCreator {

    override fun type() = TaskType.ECO_AUDIT

    override fun requiredSpeciality() = "ELEKTRICAR"

    override fun create(unit: UnitDto): MaintenanceTask {
        val hasSolar = unit.facilities.any { it.name?.contains("solar", ignoreCase = true) == true }
        val description = buildString {
            append("Provera eko standarda: potrosnja vode i struje, upravljanje otpadom")
            if (hasSolar) append(", inspekcija solarnog sistema")
        }
        return MaintenanceTask(
            name = "Eko audit za ${unit.name ?: unit.id}",
            description = description,
            estimatedDuration = if (hasSolar) 150 else 90
        )
    }
}
