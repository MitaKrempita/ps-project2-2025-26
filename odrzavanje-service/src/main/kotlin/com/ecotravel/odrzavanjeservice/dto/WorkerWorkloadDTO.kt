package com.ecotravel.odrzavanjeservice.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Opterecenje radnika - ukupno procenjeno trajanje aktivnih naloga")
data class WorkerWorkloadDTO(
    val workerId: Int,
    val workerName: String,
    val speciality: String,
    val activeOrdersCount: Int,
    val totalEstimatedMinutes: Int,
    val totalEstimatedHours: Double
)
