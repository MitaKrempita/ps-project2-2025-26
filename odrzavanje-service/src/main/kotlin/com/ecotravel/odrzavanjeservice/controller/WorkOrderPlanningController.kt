package com.ecotravel.odrzavanjeservice.controller

import com.ecotravel.odrzavanjeservice.client.SmestajFacade
import com.ecotravel.odrzavanjeservice.client.dto.AvailabilityDto
import com.ecotravel.odrzavanjeservice.client.dto.FacilityDto
import com.ecotravel.odrzavanjeservice.client.dto.UnitDto
import com.ecotravel.odrzavanjeservice.dto.ScheduleWorkOrderRequest
import com.ecotravel.odrzavanjeservice.dto.WorkOrderResponseDTO
import com.ecotravel.odrzavanjeservice.dto.WorkerWorkloadStatsDTO
import com.ecotravel.odrzavanjeservice.security.RoleChecker
import com.ecotravel.odrzavanjeservice.service.WorkOrderPlanningService
import jakarta.servlet.http.HttpServletRequest
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/planning")
@CrossOrigin(origins = ["http://localhost:8080"])
class WorkOrderPlanningController(
    private val planningService: WorkOrderPlanningService,
    private val smestajFacade: SmestajFacade,
    private val roleChecker: RoleChecker
) {

    @PostMapping("/schedule")
    fun schedule(
        @Valid @RequestBody request: ScheduleWorkOrderRequest,
        httpRequest: HttpServletRequest
    ): ResponseEntity<WorkOrderResponseDTO> {
        roleChecker.requireAnyRole(httpRequest, "ADMIN")
        return ResponseEntity.status(HttpStatus.CREATED).body(planningService.scheduleWorkOrder(request))
    }

    @GetMapping("/worker-workload")
    fun workerWorkload(): ResponseEntity<List<WorkerWorkloadStatsDTO>> =
        ResponseEntity.ok(planningService.getWorkerWorkloadStats())

    @GetMapping("/units/{unitId}")
    fun inspectUnit(@PathVariable unitId: Int): ResponseEntity<UnitDto> =
        ResponseEntity.ok(smestajFacade.fetchUnit(unitId))

    @GetMapping("/facilities/{facilityId}")
    fun inspectFacility(@PathVariable facilityId: Int): ResponseEntity<FacilityDto> =
        ResponseEntity.ok(smestajFacade.fetchFacility(facilityId))

    @GetMapping("/units/{unitId}/availability")
    fun inspectAvailability(@PathVariable unitId: Int): ResponseEntity<List<AvailabilityDto>> =
        ResponseEntity.ok(smestajFacade.fetchAvailability(unitId))
}
