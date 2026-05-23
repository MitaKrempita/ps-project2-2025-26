package com.ecotravel.odrzavanjeservice.repository

import com.ecotravel.odrzavanjeservice.model.MaintenanceTask
import org.springframework.data.jpa.repository.JpaRepository

interface MaintenanceTaskRepository : JpaRepository<MaintenanceTask, Int>
