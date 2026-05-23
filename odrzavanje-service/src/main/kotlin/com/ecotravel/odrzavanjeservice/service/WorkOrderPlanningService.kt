package com.ecotravel.odrzavanjeservice.service

import com.ecotravel.odrzavanjeservice.client.BookingFacade
import com.ecotravel.odrzavanjeservice.client.SmestajFacade
import com.ecotravel.odrzavanjeservice.config.AppConfig
import com.ecotravel.odrzavanjeservice.client.dto.UnitDto
import com.ecotravel.odrzavanjeservice.dto.ScheduleWorkOrderRequest
import com.ecotravel.odrzavanjeservice.dto.WorkOrderResponseDTO
import com.ecotravel.odrzavanjeservice.dto.WorkerWorkloadStatsDTO
import com.ecotravel.odrzavanjeservice.exception.BookingServiceUnavailableException
import com.ecotravel.odrzavanjeservice.exception.ResourceNotFoundException
import com.ecotravel.odrzavanjeservice.exception.SmestajUnavailableException
import com.ecotravel.odrzavanjeservice.exception.ValidationException
import com.ecotravel.odrzavanjeservice.exception.WorkerOverloadedException
import com.ecotravel.odrzavanjeservice.factory.MaintenanceTaskFactory
import com.ecotravel.odrzavanjeservice.factory.TaskType
import com.ecotravel.odrzavanjeservice.mapper.WorkOrderMapper
import com.ecotravel.odrzavanjeservice.model.WorkOrder
import com.ecotravel.odrzavanjeservice.model.WorkOrderStatus
import com.ecotravel.odrzavanjeservice.repository.MaintenanceTaskRepository
import com.ecotravel.odrzavanjeservice.repository.WorkOrderRepository
import com.ecotravel.odrzavanjeservice.repository.WorkerRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDate
import java.time.LocalDateTime

@Service
class WorkOrderPlanningService(
    private val smestajFacade: SmestajFacade,
    private val bookingFacade: BookingFacade,
    private val taskFactory: MaintenanceTaskFactory,
    private val workerRepository: WorkerRepository,
    private val workOrderRepository: WorkOrderRepository,
    private val maintenanceTaskRepository: MaintenanceTaskRepository,
    private val appConfig: AppConfig
) {

    private val log = LoggerFactory.getLogger(WorkOrderPlanningService::class.java)

    @Transactional
    fun scheduleWorkOrder(request: ScheduleWorkOrderRequest): WorkOrderResponseDTO {
        val unit = validateUnitForMaintenance(request.unitId, request.scheduledFor.toLocalDate(), request.expectedEnd)
        validateWorkerAssignment(request.workerId, request.taskType)
        validateNoConflictingTasks(request.unitId, request.scheduledFor)

        val task = taskFactory.create(request.taskType, unit)
        val savedTask = maintenanceTaskRepository.save(task)
        val worker = workerRepository.findById(request.workerId).orElseThrow {
            ResourceNotFoundException("Radnik sa ID ${request.workerId} ne postoji")
        }

        val workOrder = WorkOrder(
            unitId = request.unitId,
            worker = worker,
            task = savedTask,
            status = WorkOrderStatus.PENDING,
            scheduledFor = request.scheduledFor
        )
        val saved = workOrderRepository.save(workOrder)
        log.info("Kreiran radni nalog {} za jedinicu {} i radnika {}", saved.id, request.unitId, request.workerId)
        return WorkOrderMapper.toResponseDTO(saved)
    }

    fun getWorkerWorkloadStats(): List<WorkerWorkloadStatsDTO> =
        workOrderRepository.findWorkerWorkloadStats()

    internal fun validateUnitForMaintenance(unitId: Int, from: LocalDate, to: LocalDate): UnitDto {
        if (to.isBefore(from)) {
            throw ValidationException("Datum zavrsetka ne moze biti pre datuma pocetka")
        }

        val unit = smestajFacade.fetchUnit(unitId)
        if (unit.degraded) {
            throw SmestajUnavailableException(
                "Ne mogu da verifikujem jedinicu $unitId, smestaj-service nije dostupan"
            )
        }
        if (unit.name.isNullOrBlank()) {
            throw ResourceNotFoundException("Jedinica sa ID $unitId ne postoji u smestaj-service-u")
        }

        if (smestajFacade.isPeriodBlocked(unitId, from, to)) {
            throw ValidationException(
                "Jedinica $unitId je vec blokirana ili rezervisana u periodu $from do $to"
            )
        }

        val lookup = bookingFacade.findForUnit(unitId, from, to)
        if (lookup.degraded) {
            throw BookingServiceUnavailableException(
                "Rezervacije-service nije dostupan, planiranje jedinice $unitId nije moguce potvrditi"
            )
        }
        if (lookup.bookings.isNotEmpty()) {
            throw ValidationException(
                "Jedinica $unitId ima aktivnu rezervaciju u periodu $from do $to (${lookup.bookings.size} nalaza)"
            )
        }
        return unit
    }

    internal fun validateWorkerAssignment(workerId: Int, taskType: TaskType) {
        val worker = workerRepository.findById(workerId).orElseThrow {
            ResourceNotFoundException("Radnik sa ID $workerId ne postoji")
        }

        val required = taskFactory.requiredSpeciality(taskType)
        if (!worker.speciality.equals(required, ignoreCase = true)) {
            throw ValidationException(
                "Radnik ${worker.firstName} ${worker.lastName} ima specijalnost '${worker.speciality}', " +
                    "a za tip $taskType je potrebna '$required'"
            )
        }

        validateWorkerOverload(workerId)
    }

    internal fun validateWorkerOverload(workerId: Int) {
        val activeMinutes = workOrderRepository.sumActiveEstimatedDurationByWorker(workerId)
        if (activeMinutes >= appConfig.workerOverloadMinutes) {
            throw WorkerOverloadedException(
                "Radnik $workerId je preopterecen ($activeMinutes min aktivnih zadataka)"
            )
        }
    }

    internal fun validateNoConflictingTasks(unitId: Int, scheduledFor: LocalDateTime) {
        val since = scheduledFor.minusDays(30)
        val recent = workOrderRepository.findOverdueOrdersByUnit(unitId, since)
        if (recent.isNotEmpty()) {
            val ids = recent.mapNotNull { it.id }.joinToString(", ")
            throw ValidationException(
                "Jedinica $unitId ima nezavrsene ili problemicne naloge u poslednjih 30 dana: [$ids]"
            )
        }
    }
}
