package com.ecotravel.smestajservice.messaging

import com.ecotravel.smestajservice.model.AvailabilityCalendar
import com.ecotravel.smestajservice.repository.AvailabilityCalendarRepository
import com.ecotravel.smestajservice.repository.UnitRepository
import org.slf4j.LoggerFactory
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime

data class WorkOrderScheduledEvent(val workOrderId: Int, val unitId: Int, val scheduledFor: LocalDateTime, val taskName: String)
data class WorkOrderCompletedEvent(val workOrderId: Int, val unitId: Int)
data class WorkOrderCancelledEvent(val workOrderId: Int, val unitId: Int)

@Component
class WorkOrderEventConsumer(
    private val availabilityRepository: AvailabilityCalendarRepository,
    private val unitRepository: UnitRepository
) {

    private val log = LoggerFactory.getLogger(WorkOrderEventConsumer::class.java)

    @Transactional
    @RabbitListener(queues = [RabbitConfig.QUEUE_WORKORDER_SCHEDULED])
    fun onWorkOrderScheduled(event: WorkOrderScheduledEvent) {
        val unit = unitRepository.findById(event.unitId).orElse(null)
        if (unit == null) {
            log.warn("Jedinica {} ne postoji, preskacam blokadu za nalog {}", event.unitId, event.workOrderId)
            return
        }

        val reason = "Odrzavanje #${event.workOrderId}"
        if (availabilityRepository.findByUnitIdAndReason(event.unitId, reason).isNotEmpty()) return

        val date = event.scheduledFor.toLocalDate()
        val overlap = availabilityRepository.findOverlapping(event.unitId, date, date)
        if (overlap.isNotEmpty()) {
            log.warn("Datum {} za jedinicu {} vec blokiran, nalog {} ne moze biti dodat", date, event.unitId, event.workOrderId)
            return
        }

        availabilityRepository.save(AvailabilityCalendar(unit = unit, startDate = date, endDate = date, reason = reason))
        log.info("Blokirani datumi za nalog {} na jedinici {} ({})", event.workOrderId, event.unitId, date)
    }

    @Transactional
    @RabbitListener(queues = [RabbitConfig.QUEUE_WORKORDER_COMPLETED])
    fun onWorkOrderCompleted(event: WorkOrderCompletedEvent) {
        ukloniBlokadu(event.workOrderId, event.unitId)
    }

    @Transactional
    @RabbitListener(queues = [RabbitConfig.QUEUE_WORKORDER_CANCELLED])
    fun onWorkOrderCancelled(event: WorkOrderCancelledEvent) {
        ukloniBlokadu(event.workOrderId, event.unitId)
    }

    private fun ukloniBlokadu(workOrderId: Int, unitId: Int) {
        val reason = "Odrzavanje #${workOrderId}"
        val entries = availabilityRepository.findByUnitIdAndReason(unitId, reason)
        entries.forEach { availabilityRepository.delete(it) }
        if (entries.isNotEmpty()) {
            log.info("Uklonjena blokada za nalog {} na jedinici {}", workOrderId, unitId)
        }
    }
}
