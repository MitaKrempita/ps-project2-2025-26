package com.ecotravel.odrzavanjeservice.messaging

import org.slf4j.LoggerFactory
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.stereotype.Component
import java.time.LocalDateTime

data class WorkOrderScheduledEvent(val workOrderId: Int, val unitId: Int, val scheduledFor: LocalDateTime, val taskName: String)
data class WorkOrderCompletedEvent(val workOrderId: Int, val unitId: Int)
data class WorkOrderCancelledEvent(val workOrderId: Int, val unitId: Int)

@Component
class WorkOrderEventPublisher(private val rabbitTemplate: RabbitTemplate) {

    private val log = LoggerFactory.getLogger(WorkOrderEventPublisher::class.java)

    fun workOrderScheduled(event: WorkOrderScheduledEvent) {
        try {
            rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, "workorder.scheduled", event)
            log.info("Objavljen event workorder.scheduled za nalog {}", event.workOrderId)
        } catch (e: Exception) {
            log.warn("Nije moguće objaviti workorder.scheduled za nalog {}: {}", event.workOrderId, e.message)
        }
    }

    fun workOrderCompleted(event: WorkOrderCompletedEvent) {
        try {
            rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, "workorder.completed", event)
            log.info("Objavljen event workorder.completed za nalog {}", event.workOrderId)
        } catch (e: Exception) {
            log.warn("Nije moguće objaviti workorder.completed za nalog {}: {}", event.workOrderId, e.message)
        }
    }

    fun workOrderCancelled(event: WorkOrderCancelledEvent) {
        try {
            rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, "workorder.cancelled", event)
            log.info("Objavljen event workorder.cancelled za nalog {}", event.workOrderId)
        } catch (e: Exception) {
            log.warn("Nije moguće objaviti workorder.cancelled za nalog {}: {}", event.workOrderId, e.message)
        }
    }
}
