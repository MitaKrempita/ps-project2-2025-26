package com.ecotravel.smestajservice.messaging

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
        const val QUEUE_WORKORDER_SCHEDULED = "smestaj.workorder.scheduled.queue"
        const val QUEUE_WORKORDER_COMPLETED = "smestaj.workorder.completed.queue"
        const val QUEUE_WORKORDER_CANCELLED = "smestaj.workorder.cancelled.queue"
    }

    @Bean fun exchange() = TopicExchange(EXCHANGE, true, false)

    @Bean fun workorderScheduledQueue() = Queue(QUEUE_WORKORDER_SCHEDULED, true)
    @Bean fun workorderCompletedQueue() = Queue(QUEUE_WORKORDER_COMPLETED, true)
    @Bean fun workorderCancelledQueue() = Queue(QUEUE_WORKORDER_CANCELLED, true)

    @Bean fun bindScheduled(workorderScheduledQueue: Queue, exchange: TopicExchange): Binding =
        BindingBuilder.bind(workorderScheduledQueue).to(exchange).with("workorder.scheduled")

    @Bean fun bindCompleted(workorderCompletedQueue: Queue, exchange: TopicExchange): Binding =
        BindingBuilder.bind(workorderCompletedQueue).to(exchange).with("workorder.completed")

    @Bean fun bindCancelled(workorderCancelledQueue: Queue, exchange: TopicExchange): Binding =
        BindingBuilder.bind(workorderCancelledQueue).to(exchange).with("workorder.cancelled")

    @Bean fun messageConverter() = Jackson2JsonMessageConverter()

    @Bean fun rabbitTemplate(connectionFactory: ConnectionFactory, messageConverter: Jackson2JsonMessageConverter): RabbitTemplate {
        val template = RabbitTemplate(connectionFactory)
        template.messageConverter = messageConverter
        return template
    }
}
