package com.ecotravel.odrzavanjeservice.repository

import com.ecotravel.odrzavanjeservice.dto.WorkerWorkloadStatsDTO
import com.ecotravel.odrzavanjeservice.model.WorkOrder
import com.ecotravel.odrzavanjeservice.model.WorkOrderStatus
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import java.time.LocalDateTime

interface WorkOrderRepository : JpaRepository<WorkOrder, Int> {

    fun findByUnitId(unitId: Int): List<WorkOrder>

    fun findByWorkerId(workerId: Int): List<WorkOrder>

    fun findByStatus(status: WorkOrderStatus): List<WorkOrder>

    fun findByUnitIdAndStatusIn(unitId: Int, statuses: List<WorkOrderStatus>): List<WorkOrder>

    @Query("SELECT wo FROM WorkOrder wo WHERE wo.unitId = :unitId AND wo.status NOT IN (com.ecotravel.odrzavanjeservice.model.WorkOrderStatus.COMPLETED, com.ecotravel.odrzavanjeservice.model.WorkOrderStatus.CANCELLED)")
    fun findActiveByUnitId(unitId: Int): List<WorkOrder>

    @Query("SELECT COALESCE(SUM(wo.task.estimatedDuration), 0) FROM WorkOrder wo WHERE wo.worker.id = :workerId AND wo.status NOT IN (com.ecotravel.odrzavanjeservice.model.WorkOrderStatus.COMPLETED, com.ecotravel.odrzavanjeservice.model.WorkOrderStatus.CANCELLED)")
    fun sumActiveEstimatedDurationByWorker(workerId: Int): Int

    @Query(
        """
        SELECT new com.ecotravel.odrzavanjeservice.dto.WorkerWorkloadStatsDTO(
            w.id,
            CONCAT(w.firstName, ' ', w.lastName),
            w.speciality,
            SUM(CASE WHEN wo.status NOT IN (com.ecotravel.odrzavanjeservice.model.WorkOrderStatus.COMPLETED, com.ecotravel.odrzavanjeservice.model.WorkOrderStatus.CANCELLED) THEN 1 ELSE 0 END),
            SUM(CASE WHEN wo.status IN (com.ecotravel.odrzavanjeservice.model.WorkOrderStatus.COMPLETED, com.ecotravel.odrzavanjeservice.model.WorkOrderStatus.CANCELLED) THEN 1 ELSE 0 END),
            COALESCE(AVG(CAST(t.estimatedDuration AS double)), 0.0)
        )
        FROM Worker w
        LEFT JOIN WorkOrder wo ON wo.worker = w
        LEFT JOIN wo.task t
        GROUP BY w.id, w.firstName, w.lastName, w.speciality
        ORDER BY SUM(CASE WHEN wo.status NOT IN (com.ecotravel.odrzavanjeservice.model.WorkOrderStatus.COMPLETED, com.ecotravel.odrzavanjeservice.model.WorkOrderStatus.CANCELLED) THEN 1 ELSE 0 END) DESC
        """
    )
    fun findWorkerWorkloadStats(): List<WorkerWorkloadStatsDTO>

    @Query(
        """
        SELECT DISTINCT wo FROM WorkOrder wo
        JOIN FETCH wo.task t
        JOIN FETCH wo.worker w
        LEFT JOIN MaintenanceLog ml ON ml.workOrder = wo
        WHERE wo.unitId = :unitId
          AND wo.scheduledFor >= :since
          AND wo.status NOT IN (com.ecotravel.odrzavanjeservice.model.WorkOrderStatus.COMPLETED, com.ecotravel.odrzavanjeservice.model.WorkOrderStatus.CANCELLED)
        ORDER BY wo.scheduledFor DESC
        """
    )
    fun findOverdueOrdersByUnit(unitId: Int, since: LocalDateTime): List<WorkOrder>
}
