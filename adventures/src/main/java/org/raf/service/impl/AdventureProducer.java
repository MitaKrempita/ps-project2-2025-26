package org.raf.service.impl;

import org.raf.config.RabbitMQConfig;
import rs.raf.AdventureEventDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdventureProducer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendAdventureEvent(Long adventureId, Long guideId, String action) {
        AdventureEventDTO event = new AdventureEventDTO(adventureId, guideId, action);

        String routingKey = action.equals("CREATED") ? RabbitMQConfig.ROUTING_KEY_CREATED : RabbitMQConfig.ROUTING_KEY_DELETED;

        System.out.println(">>> [RabbitMQ] Saljem dogadjaj na " + routingKey + " -> " + event);

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE,
                routingKey,
                event
        );
    }
}
