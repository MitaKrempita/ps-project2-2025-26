package com.ecotravel.odrzavanjeservice.controller

import com.ecotravel.odrzavanjeservice.dto.MaintenanceLogResponseDTO
import com.ecotravel.odrzavanjeservice.service.MaintenanceLogService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/maintenance-logs")
@CrossOrigin(origins = ["http://localhost:8080"])
class MaintenanceLogController(
    private val maintenanceLogService: MaintenanceLogService
) {

    @GetMapping
    fun getAllLogs(): ResponseEntity<List<MaintenanceLogResponseDTO>> =
        ResponseEntity.ok(maintenanceLogService.getAllLogs())

    @GetMapping("/unit/{unitId}")
    fun getLogsByUnit(@PathVariable unitId: Int): ResponseEntity<List<MaintenanceLogResponseDTO>> =
        ResponseEntity.ok(maintenanceLogService.getLogsByUnit(unitId))
}
