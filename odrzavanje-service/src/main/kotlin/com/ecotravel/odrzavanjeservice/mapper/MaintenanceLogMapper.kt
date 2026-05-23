package com.ecotravel.odrzavanjeservice.mapper

import com.ecotravel.odrzavanjeservice.dto.MaintenanceLogResponseDTO
import com.ecotravel.odrzavanjeservice.model.MaintenanceLog

object MaintenanceLogMapper {

    fun toResponseDTO(log: MaintenanceLog) = MaintenanceLogResponseDTO(
        id = log.id!!,
        unitId = log.unitId!!,
        workOrderId = log.workOrder!!.id!!,
        taskName = log.workOrder!!.task!!.name!!,
        workerName = "${log.workOrder!!.worker!!.firstName} ${log.workOrder!!.worker!!.lastName}",
        description = log.description!!,
        completedAt = log.completedAt!!
    )
}
