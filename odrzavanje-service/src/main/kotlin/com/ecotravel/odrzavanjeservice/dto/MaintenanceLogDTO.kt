package com.ecotravel.odrzavanjeservice.dto

import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDateTime

@Schema(description = "Zapis u istoriji odrzavanja")
data class MaintenanceLogResponseDTO(
    val id: Int,
    val unitId: Int,
    val workOrderId: Int,
    val taskName: String,
    val workerName: String,
    val description: String,
    val completedAt: LocalDateTime
)
