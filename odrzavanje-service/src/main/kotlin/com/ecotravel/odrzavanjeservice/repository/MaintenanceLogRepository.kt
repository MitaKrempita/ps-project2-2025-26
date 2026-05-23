package com.ecotravel.odrzavanjeservice.repository

import com.ecotravel.odrzavanjeservice.model.MaintenanceLog
import org.springframework.data.jpa.repository.JpaRepository

interface MaintenanceLogRepository : JpaRepository<MaintenanceLog, Int> {

    fun findByUnitId(unitId: Int): List<MaintenanceLog>
}
