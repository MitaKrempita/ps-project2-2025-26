package com.ecotravel.odrzavanjeservice.controller

import com.ecotravel.odrzavanjeservice.dto.MaintenanceTaskDTO
import com.ecotravel.odrzavanjeservice.service.MaintenanceTaskService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/maintenance-tasks")
@CrossOrigin(origins = ["http://localhost:8080"])
class MaintenanceTaskController(
    private val maintenanceTaskService: MaintenanceTaskService
) {

    @GetMapping
    fun getAllTasks(): ResponseEntity<List<MaintenanceTaskDTO>> =
        ResponseEntity.ok(maintenanceTaskService.getAllTasks())

    @GetMapping("/{id}")
    fun getTask(@PathVariable id: Int): ResponseEntity<MaintenanceTaskDTO> =
        ResponseEntity.ok(maintenanceTaskService.getTaskById(id))

    @PostMapping
    fun createTask(@Valid @RequestBody dto: MaintenanceTaskDTO): ResponseEntity<MaintenanceTaskDTO> =
        ResponseEntity.status(HttpStatus.CREATED).body(maintenanceTaskService.createTask(dto))

    @PutMapping("/{id}")
    fun updateTask(
        @PathVariable id: Int,
        @Valid @RequestBody dto: MaintenanceTaskDTO
    ): ResponseEntity<MaintenanceTaskDTO> =
        ResponseEntity.ok(maintenanceTaskService.updateTask(id, dto))

    @DeleteMapping("/{id}")
    fun deleteTask(@PathVariable id: Int): ResponseEntity<Void> {
        maintenanceTaskService.deleteTask(id)
        return ResponseEntity.noContent().build()
    }
}
