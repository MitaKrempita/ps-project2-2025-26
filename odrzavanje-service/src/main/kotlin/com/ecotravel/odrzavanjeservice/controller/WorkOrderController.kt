package com.ecotravel.odrzavanjeservice.controller

import com.ecotravel.odrzavanjeservice.dto.WorkOrderCreateDTO
import com.ecotravel.odrzavanjeservice.dto.WorkOrderResponseDTO
import com.ecotravel.odrzavanjeservice.security.RoleChecker
import com.ecotravel.odrzavanjeservice.service.WorkOrderService
import jakarta.servlet.http.HttpServletRequest
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/work-orders")
@CrossOrigin(origins = ["http://localhost:8080"])
class WorkOrderController(
    private val workOrderService: WorkOrderService,
    private val roleChecker: RoleChecker
) {

    @GetMapping
    fun getAllWorkOrders(@RequestParam(required = false) status: String?): ResponseEntity<List<WorkOrderResponseDTO>> {
        val result = if (status != null) {
            workOrderService.getWorkOrdersByStatus(status)
        } else {
            workOrderService.getAllWorkOrders()
        }
        return ResponseEntity.ok(result)
    }

    @GetMapping("/{id}")
    fun getWorkOrder(@PathVariable id: Int): ResponseEntity<WorkOrderResponseDTO> =
        ResponseEntity.ok(workOrderService.getWorkOrderById(id))

    @GetMapping("/unit/{unitId}")
    fun getByUnit(@PathVariable unitId: Int): ResponseEntity<List<WorkOrderResponseDTO>> =
        ResponseEntity.ok(workOrderService.getWorkOrdersByUnit(unitId))

    @GetMapping("/unit/{unitId}/active")
    fun getActiveByUnit(@PathVariable unitId: Int): ResponseEntity<List<WorkOrderResponseDTO>> =
        ResponseEntity.ok(workOrderService.getActiveByUnit(unitId))

    @PostMapping
    fun createWorkOrder(
        @Valid @RequestBody dto: WorkOrderCreateDTO,
        httpRequest: HttpServletRequest
    ): ResponseEntity<WorkOrderResponseDTO> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        return ResponseEntity.status(HttpStatus.CREATED).body(workOrderService.createWorkOrder(dto))
    }

    @PatchMapping("/{id}/status")
    fun updateStatus(
        @PathVariable id: Int,
        @RequestParam status: String,
        httpRequest: HttpServletRequest
    ): ResponseEntity<WorkOrderResponseDTO> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        return ResponseEntity.ok(workOrderService.updateStatus(id, status))
    }

    @DeleteMapping("/{id}")
    fun deleteWorkOrder(@PathVariable id: Int, httpRequest: HttpServletRequest): ResponseEntity<Void> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        workOrderService.deleteWorkOrder(id)
        return ResponseEntity.noContent().build()
    }
}
