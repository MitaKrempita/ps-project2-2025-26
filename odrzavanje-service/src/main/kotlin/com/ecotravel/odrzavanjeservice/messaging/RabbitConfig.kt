package com.ecotravel.odrzavanjeservice.messaging

import org.springframework.amqp.core.Binding
import org.springframework.amqp.core.BindingBuilder
import org.springframework.amqp.core.Queue
import org.springframework.amqp.core.TopicExchange
import org.springframework.amqp.rabbit.connection.ConnectionFactory
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class RabbitConfig {

    companion object {
        const val EXCHANGE = "ecotravel.exchange"
        const val QUEUE_UNIT_DELETED = "odrzavanje.unit.deleted.queue"
    }

    @Bean fun exchange() = TopicExchange(EXCHANGE, true, false)

    @Bean fun unitDeletedQueue() = Queue(QUEUE_UNIT_DELETED, true)

    @Bean fun bindUnitDeleted(unitDeletedQueue: Queue, exchange: TopicExchange): Binding =
        BindingBuilder.bind(unitDeletedQueue).to(exchange).with("unit.deleted")

    @Bean fun messageConverter() = Jackson2JsonMessageConverter()

    @Bean fun rabbitTemplate(connectionFactory: ConnectionFactory, messageConverter: Jackson2JsonMessageConverter): RabbitTemplate {
        val template = RabbitTemplate(connectionFactory)
        template.messageConverter = messageConverter
        return template
    }
}
