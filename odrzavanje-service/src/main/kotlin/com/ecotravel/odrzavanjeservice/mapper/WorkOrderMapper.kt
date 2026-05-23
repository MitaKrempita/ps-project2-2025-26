package com.ecotravel.odrzavanjeservice.mapper

import com.ecotravel.odrzavanjeservice.dto.WorkOrderResponseDTO
import com.ecotravel.odrzavanjeservice.model.WorkOrder

object WorkOrderMapper {

    fun toResponseDTO(order: WorkOrder) = WorkOrderResponseDTO(
        id = order.id!!,
        unitId = order.unitId!!,
        workerName = "${order.worker!!.firstName} ${order.worker!!.lastName}",
        workerSpeciality = order.worker!!.speciality!!,
        taskName = order.task!!.name!!,
        estimatedDuration = order.task!!.estimatedDuration!!,
        status = order.status.name,
        scheduledFor = order.scheduledFor!!,
        completionDate = order.completionDate
    )
}
