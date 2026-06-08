package com.ecotravel.odrzavanjeservice.messaging

import com.ecotravel.odrzavanjeservice.model.WorkOrderStatus
import com.ecotravel.odrzavanjeservice.repository.WorkOrderRepository
import org.slf4j.LoggerFactory
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional

data class UnitDeletedEvent(val unitId: Int, val name: String)

@Component
class UnitEventConsumer(private val workOrderRepository: WorkOrderRepository) {

    private val log = LoggerFactory.getLogger(UnitEventConsumer::class.java)

    @Transactional
    @RabbitListener(queues = [RabbitConfig.QUEUE_UNIT_DELETED])
    fun onUnitDeleted(event: UnitDeletedEvent) {
        val aktivni = workOrderRepository.findByUnitIdAndStatusIn(
            event.unitId,
            listOf(WorkOrderStatus.PENDING, WorkOrderStatus.IN_PROGRESS)
        )

        aktivni.forEach { it.status = WorkOrderStatus.CANCELLED }
        workOrderRepository.saveAll(aktivni)

        log.info("Otkazano {} naloga za obrisanu jedinicu {} ({})", aktivni.size, event.unitId, event.name)
    }
}
