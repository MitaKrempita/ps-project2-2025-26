package com.ecotravel.odrzavanjeservice.controller

import com.ecotravel.odrzavanjeservice.dto.WorkerDTO
import com.ecotravel.odrzavanjeservice.dto.WorkerWorkloadDTO
import com.ecotravel.odrzavanjeservice.security.RoleChecker
import com.ecotravel.odrzavanjeservice.service.WorkerService
import jakarta.servlet.http.HttpServletRequest
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/workers")
@CrossOrigin(origins = ["http://localhost:8080"])
class WorkerController(
    private val workerService: WorkerService,
    private val roleChecker: RoleChecker
) {

    @GetMapping
    fun getAllWorkers(@RequestParam(required = false) speciality: String?): ResponseEntity<List<WorkerDTO>> {
        val result = if (speciality != null) {
            workerService.getWorkersBySpeciality(speciality)
        } else {
            workerService.getAllWorkers()
        }
        return ResponseEntity.ok(result)
    }

    @GetMapping("/{id}")
    fun getWorker(@PathVariable id: Int): ResponseEntity<WorkerDTO> =
        ResponseEntity.ok(workerService.getWorkerById(id))

    @GetMapping("/{id}/workload")
    fun getWorkerWorkload(@PathVariable id: Int): ResponseEntity<WorkerWorkloadDTO> =
        ResponseEntity.ok(workerService.getWorkerWorkload(id))

    @PostMapping
    fun createWorker(
        @Valid @RequestBody dto: WorkerDTO,
        httpRequest: HttpServletRequest
    ): ResponseEntity<WorkerDTO> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        return ResponseEntity.status(HttpStatus.CREATED).body(workerService.createWorker(dto))
    }

    @PutMapping("/{id}")
    fun updateWorker(
        @PathVariable id: Int,
        @Valid @RequestBody dto: WorkerDTO,
        httpRequest: HttpServletRequest
    ): ResponseEntity<WorkerDTO> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        return ResponseEntity.ok(workerService.updateWorker(id, dto))
    }

    @DeleteMapping("/{id}")
    fun deleteWorker(@PathVariable id: Int, httpRequest: HttpServletRequest): ResponseEntity<Void> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        workerService.deleteWorker(id)
        return ResponseEntity.noContent().build()
    }
}
