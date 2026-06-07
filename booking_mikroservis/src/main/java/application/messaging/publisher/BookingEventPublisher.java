package application.messaging.publisher;

import application.messaging.event.BookingChangedEvent;
import domain.model.BookingFinancialSummaryModel;
import domain.model.BookingModel;
import infrastructure.config.RabbitMqConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.core.MessageDeliveryMode;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class BookingEventPublisher {
    private static final Logger log = LoggerFactory.getLogger(BookingEventPublisher.class);

    private final RabbitTemplate rabbitTemplate;

    public BookingEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishCreated(BookingModel booking, BookingFinancialSummaryModel summary) {
        publish("BOOKING_CREATED", RabbitMqConfig.BOOKING_CREATED_ROUTING_KEY, booking, summary);
    }

    public void publishUpdated(BookingModel booking, BookingFinancialSummaryModel summary) {
        publish("BOOKING_UPDATED", RabbitMqConfig.BOOKING_UPDATED_ROUTING_KEY, booking, summary);
    }

    public void publishDeleted(BookingModel booking, Double finalTotal) {
        BookingChangedEvent event = baseEvent("BOOKING_DELETED", booking);
        event.setBasePrice(booking.getTotalPrice());
        event.setFinalBookingTotal(finalTotal);
        send(RabbitMqConfig.BOOKING_DELETED_ROUTING_KEY, event);
    }

    private void publish(String eventType, String routingKey, BookingModel booking, BookingFinancialSummaryModel summary) {
        BookingChangedEvent event = baseEvent(eventType, booking);
        if (summary != null) {
            event.setBasePrice(summary.getBasePrice());
            event.setFinalBookingTotal(summary.getFinalBookingTotal());
        } else {
            event.setBasePrice(booking.getTotalPrice());
            event.setFinalBookingTotal(booking.getTotalPrice());
        }
        send(routingKey, event);
    }

    private BookingChangedEvent baseEvent(String eventType, BookingModel booking) {
        BookingChangedEvent event = new BookingChangedEvent();
        event.setEventId(UUID.randomUUID().toString());
        event.setEventType(eventType);
        event.setBookingId(booking.getId());
        event.setGuestId(booking.getGuestId());
        event.setPolicyId(booking.getPolicyId());
        event.setStatus(booking.getStatus());
        event.setOccurredAt(Instant.now());
        return event;
    }

    private void send(String routingKey, BookingChangedEvent event) {
        try {
            rabbitTemplate.convertAndSend(
                    RabbitMqConfig.EVENTS_EXCHANGE,
                    routingKey,
                    event,
                    message -> {
                        message.getMessageProperties().setDeliveryMode(MessageDeliveryMode.PERSISTENT);
                        return message;
                    });
        } catch (AmqpException ex) {
            log.warn("Booking event {} could not be published immediately: {}", event.getEventId(), ex.getMessage());
        }
    }
}
