package com.ecotravel.odrzavanjeservice.dto

import com.ecotravel.odrzavanjeservice.factory.TaskType
import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.NotNull
import java.time.LocalDate
import java.time.LocalDateTime

@Schema(description = "Zahtev za zakazivanje radnog naloga odrzavanja")
data class ScheduleWorkOrderRequest(

    @field:NotNull(message = "ID jedinice je obavezan")
    @Schema(description = "ID smestajne jedinice", example = "1")
    val unitId: Int,

    @field:NotNull(message = "ID radnika je obavezan")
    @Schema(description = "ID radnika", example = "2")
    val workerId: Int,

    @field:NotNull(message = "Tip zadatka je obavezan")
    @Schema(description = "Tip odrzavanja")
    val taskType: TaskType,

    @field:NotNull(message = "Datum pocetka rada je obavezan")
    @Schema(description = "Pocetak perioda rada", example = "2026-07-15T09:00:00")
    val scheduledFor: LocalDateTime,

    @field:NotNull(message = "Datum zavrsetka rada je obavezan")
    @Schema(description = "Kraj perioda rada (za proveru zauzetosti jedinice)", example = "2026-07-15")
    val expectedEnd: LocalDate
)
