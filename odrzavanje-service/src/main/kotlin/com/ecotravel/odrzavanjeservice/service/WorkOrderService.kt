package com.ecotravel.odrzavanjeservice.service

import com.ecotravel.odrzavanjeservice.dto.WorkOrderCreateDTO
import com.ecotravel.odrzavanjeservice.dto.WorkOrderResponseDTO
import com.ecotravel.odrzavanjeservice.exception.BadRequestException
import com.ecotravel.odrzavanjeservice.exception.ResourceNotFoundException
import com.ecotravel.odrzavanjeservice.mapper.WorkOrderMapper
import com.ecotravel.odrzavanjeservice.model.MaintenanceLog
import com.ecotravel.odrzavanjeservice.model.WorkOrder
import com.ecotravel.odrzavanjeservice.model.WorkOrderStatus
import com.ecotravel.odrzavanjeservice.repository.MaintenanceLogRepository
import com.ecotravel.odrzavanjeservice.repository.MaintenanceTaskRepository
import com.ecotravel.odrzavanjeservice.repository.WorkOrderRepository
import com.ecotravel.odrzavanjeservice.repository.WorkerRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDate
import java.time.LocalDateTime

@Service
@Transactional
class WorkOrderService(
    private val workOrderRepository: WorkOrderRepository,
    private val workerRepository: WorkerRepository,
    private val maintenanceTaskRepository: MaintenanceTaskRepository,
    private val maintenanceLogRepository: MaintenanceLogRepository,
    private val planningService: WorkOrderPlanningService
) {

    fun getAllWorkOrders(): List<WorkOrderResponseDTO> =
        workOrderRepository.findAll().map { WorkOrderMapper.toResponseDTO(it) }

    fun getWorkOrderById(id: Int): WorkOrderResponseDTO {
        val order = workOrderRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Radni nalog sa ID $id ne postoji") }
        return WorkOrderMapper.toResponseDTO(order)
    }

    fun getWorkOrdersByStatus(status: String): List<WorkOrderResponseDTO> =
        workOrderRepository.findByStatus(parseStatus(status))
            .map { WorkOrderMapper.toResponseDTO(it) }

    fun getWorkOrdersByUnit(unitId: Int): List<WorkOrderResponseDTO> =
        workOrderRepository.findByUnitId(unitId).map { WorkOrderMapper.toResponseDTO(it) }

    fun getActiveByUnit(unitId: Int): List<WorkOrderResponseDTO> =
        workOrderRepository.findActiveByUnitId(unitId).map { WorkOrderMapper.toResponseDTO(it) }

    fun createWorkOrder(dto: WorkOrderCreateDTO): WorkOrderResponseDTO {
        if (dto.scheduledFor.isBefore(LocalDateTime.now())) {
            throw BadRequestException("Planirani termin ne moze biti u proslosti")
        }

        val worker = workerRepository.findById(dto.workerId)
            .orElseThrow { ResourceNotFoundException("Radnik sa ID ${dto.workerId} ne postoji") }
        val task = maintenanceTaskRepository.findById(dto.taskId)
            .orElseThrow { ResourceNotFoundException("Zadatak sa ID ${dto.taskId} ne postoji") }

        val termin = dto.scheduledFor.toLocalDate()
        planningService.validateUnitForMaintenance(dto.unitId, termin, termin)
        planningService.validateNoConflictingTasks(dto.unitId, dto.scheduledFor)
        planningService.validateWorkerOverload(dto.workerId)

        val order = WorkOrder(
            unitId = dto.unitId,
            worker = worker,
            task = task,
            status = WorkOrderStatus.PENDING,
            scheduledFor = dto.scheduledFor
        )
        val saved = workOrderRepository.save(order)
        return WorkOrderMapper.toResponseDTO(saved)
    }

    fun updateStatus(id: Int, newStatus: String): WorkOrderResponseDTO {
        val order = workOrderRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Radni nalog sa ID $id ne postoji") }

        val target = parseStatus(newStatus)

        val allowed = mapOf(
            WorkOrderStatus.PENDING to WorkOrderStatus.IN_PROGRESS,
            WorkOrderStatus.IN_PROGRESS to WorkOrderStatus.COMPLETED
        )

        val expectedNext = allowed[order.status]
            ?: throw BadRequestException("Nalog sa statusom '${order.status}' ne moze dalje da napreduje")

        if (target != expectedNext) {
            throw BadRequestException("Iz statusa '${order.status}' moguc je samo prelaz u '$expectedNext'")
        }

        order.status = target

        if (target == WorkOrderStatus.COMPLETED) {
            order.completionDate = LocalDate.now()
            val log = MaintenanceLog(
                unitId = order.unitId,
                workOrder = order,
                description = "Zavrsen zadatak: ${order.task!!.name}",
                completedAt = LocalDateTime.now()
            )
            maintenanceLogRepository.save(log)
        }

        val saved = workOrderRepository.save(order)
        return WorkOrderMapper.toResponseDTO(saved)
    }

    fun deleteWorkOrder(id: Int) {
        val order = workOrderRepository.findById(id)
            .orElseThrow { ResourceNotFoundException("Radni nalog sa ID $id ne postoji") }

        if (order.status == WorkOrderStatus.IN_PROGRESS) {
            throw BadRequestException("Ne moze se obrisati nalog koji je u toku")
        }
        workOrderRepository.deleteById(id)
    }

    private fun parseStatus(raw: String): WorkOrderStatus =
        try {
            WorkOrderStatus.valueOf(raw.uppercase())
        } catch (e: IllegalArgumentException) {
            throw BadRequestException("Nepoznat status: '$raw'. Dozvoljeno: PENDING, IN_PROGRESS, COMPLETED")
        }
}
