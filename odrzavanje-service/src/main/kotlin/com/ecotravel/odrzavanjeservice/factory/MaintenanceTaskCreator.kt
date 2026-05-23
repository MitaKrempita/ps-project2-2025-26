package com.ecotravel.odrzavanjeservice.factory

import com.ecotravel.odrzavanjeservice.client.dto.UnitDto
import com.ecotravel.odrzavanjeservice.model.MaintenanceTask

interface MaintenanceTaskCreator {

    fun type(): TaskType

    fun requiredSpeciality(): String

    fun create(unit: UnitDto): MaintenanceTask
}
