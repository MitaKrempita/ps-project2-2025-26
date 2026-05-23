package com.ecotravel.odrzavanjeservice.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotNull
import java.time.LocalDate
import java.time.LocalDateTime

@Schema(description = "Zahtev za kreiranje radnog naloga")
data class WorkOrderCreateDTO(

    @field:NotNull(message = "ID smestajne jedinice je obavezan")
    @Schema(description = "ID smestajne jedinice (iz smestaj-service)", example = "1")
    val unitId: Int,

    @field:NotNull(message = "ID radnika je obavezan")
    @Schema(description = "ID zaduzenog radnika", example = "1")
    val workerId: Int,

    @field:NotNull(message = "ID zadatka je obavezan")
    @Schema(description = "ID tipa zadatka", example = "1")
    val taskId: Int,

    @field:NotNull(message = "Planirani termin je obavezan")
    @Schema(description = "Planirani termin izvrsenja", example = "2026-05-15T09:30:00")
    val scheduledFor: LocalDateTime
)

@Schema(description = "Prikaz radnog naloga")
data class WorkOrderResponseDTO(
    val id: Int,
    val unitId: Int,
    val workerName: String,
    val workerSpeciality: String,
    val taskName: String,
    val estimatedDuration: Int,
    val status: String,
    val scheduledFor: LocalDateTime,
    val completionDate: LocalDate?
)
