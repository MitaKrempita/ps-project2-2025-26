package infrastructure.config;

import application.messaging.event.PaymentRecordedEvent;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.DefaultClassMapper;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class RabbitMqConfig {
    public static final String EVENTS_EXCHANGE = "eco.events";
    public static final String BOOKING_EVENTS_FOR_FINANCE_QUEUE = "finance.booking-events";
    public static final String FINANCE_EVENTS_FOR_BOOKING_QUEUE = "booking.finance-events";
    public static final String BOOKING_ROUTING_PREFIX = "booking.";
    public static final String FINANCE_ROUTING_PREFIX = "finance.";
    public static final String BOOKING_CREATED_ROUTING_KEY = "booking.created";
    public static final String BOOKING_UPDATED_ROUTING_KEY = "booking.updated";
    public static final String BOOKING_DELETED_ROUTING_KEY = "booking.deleted";

    @Bean
    TopicExchange ecoEventsExchange() {
        return new TopicExchange(EVENTS_EXCHANGE, true, false);
    }

    @Bean
    Queue bookingEventsForFinanceQueue() {
        return new Queue(BOOKING_EVENTS_FOR_FINANCE_QUEUE, true);
    }

    @Bean
    Queue financeEventsForBookingQueue() {
        return new Queue(FINANCE_EVENTS_FOR_BOOKING_QUEUE, true);
    }

    @Bean
    Binding bookingEventsForFinanceBinding(Queue bookingEventsForFinanceQueue, TopicExchange ecoEventsExchange) {
        return BindingBuilder.bind(bookingEventsForFinanceQueue)
                .to(ecoEventsExchange)
                .with(BOOKING_ROUTING_PREFIX + "#");
    }

    @Bean
    Binding financeEventsForBookingBinding(Queue financeEventsForBookingQueue, TopicExchange ecoEventsExchange) {
        return BindingBuilder.bind(financeEventsForBookingQueue)
                .to(ecoEventsExchange)
                .with(FINANCE_ROUTING_PREFIX + "#");
    }

    @Bean
    MessageConverter rabbitMessageConverter() {
        Jackson2JsonMessageConverter converter = new Jackson2JsonMessageConverter();
        DefaultClassMapper classMapper = new DefaultClassMapper();
        Map<String, Class<?>> idClassMapping = new HashMap<>();
        idClassMapping.put("main.application.messaging.event.PaymentRecordedEvent", PaymentRecordedEvent.class);
        classMapper.setIdClassMapping(idClassMapping);
        classMapper.setTrustedPackages("application.messaging.event", "main.application.messaging.event");
        converter.setClassMapper(classMapper);
        return converter;
    }
}
