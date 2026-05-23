package com.ecotravel.odrzavanjeservice.dto

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Agregirane statistike opterecenja radnika")
data class WorkerWorkloadStatsDTO(
    val workerId: Int,
    val workerName: String,
    val speciality: String,
    val openOrders: Long,
    val completedOrders: Long,
    val avgEstimatedMinutes: Double
)
