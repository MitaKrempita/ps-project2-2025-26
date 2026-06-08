package com.ecotravel.smestajservice.messaging

import org.slf4j.LoggerFactory
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.stereotype.Component

data class UnitCreatedEvent(val unitId: Int, val name: String, val unitType: String, val city: String)
data class UnitDeletedEvent(val unitId: Int, val name: String)

@Component
class UnitEventPublisher(private val rabbitTemplate: RabbitTemplate) {

    private val log = LoggerFactory.getLogger(UnitEventPublisher::class.java)

    fun unitCreated(event: UnitCreatedEvent) {
        try {
            rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, "unit.created", event)
            log.info("Objavljen event unit.created za jedinicu {}", event.unitId)
        } catch (e: Exception) {
            log.warn("Nije moguće objaviti unit.created za jedinicu {}: {}", event.unitId, e.message)
        }
    }

    fun unitDeleted(event: UnitDeletedEvent) {
        try {
            rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, "unit.deleted", event)
            log.info("Objavljen event unit.deleted za jedinicu {}", event.unitId)
        } catch (e: Exception) {
            log.warn("Nije moguće objaviti unit.deleted za jedinicu {}: {}", event.unitId, e.message)
        }
    }
}
