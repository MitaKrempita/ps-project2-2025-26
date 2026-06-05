package org.raf.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE = "adventure_exchange";

    // Operacija 1: Kreiranje
    public static final String QUEUE_CREATED = "adventure_created_queue";
    public static final String ROUTING_KEY_CREATED = "adventure_created_key";

    // Operacija 2: Brisanje
    public static final String QUEUE_DELETED = "adventure_deleted_queue";
    public static final String ROUTING_KEY_DELETED = "adventure_deleted_key";

    @Bean
    public TopicExchange exchange() { return new TopicExchange(EXCHANGE); }

    // Red i Binding za kreiranje
    @Bean
    public Queue queueCreated() { return new Queue(QUEUE_CREATED); }
    @Bean
    public Binding bindingCreated(Queue queueCreated, TopicExchange exchange) {
        return BindingBuilder.bind(queueCreated).to(exchange).with(ROUTING_KEY_CREATED);
    }

    // Red i Binding za brisanje
    @Bean
    public Queue queueDeleted() { return new Queue(QUEUE_DELETED); }
    @Bean
    public Binding bindingDeleted(Queue queueDeleted, TopicExchange exchange) {
        return BindingBuilder.bind(queueDeleted).to(exchange).with(ROUTING_KEY_DELETED);
    }

    @Bean
    public MessageConverter jsonMessageConverter() { return new Jackson2JsonMessageConverter(); }

    @Bean
    public RabbitAdmin rabbitAdmin(ConnectionFactory connectionFactory) { return new RabbitAdmin(connectionFactory); }

    @Bean
    public ApplicationRunner initializeQueues(RabbitAdmin rabbitAdmin) {
        return args -> {
            rabbitAdmin.initialize();
            System.out.println(">>> RABBITMQ: Redovi za avanture su uspešno kreirani u brokeru!");
        };
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, MessageConverter jsonMessageConverter) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jsonMessageConverter);
        rabbitTemplate.setObservationEnabled(true);
        return rabbitTemplate;
    }
}