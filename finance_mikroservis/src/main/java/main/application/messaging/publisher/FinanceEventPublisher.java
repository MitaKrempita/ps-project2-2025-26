package main.application.messaging.publisher;

import main.application.messaging.event.PaymentRecordedEvent;
import main.config.RabbitMqConfig;
import main.domain.models.InvoiceModel;
import main.domain.models.TransactionModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.core.MessageDeliveryMode;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class FinanceEventPublisher {
    private static final Logger log = LoggerFactory.getLogger(FinanceEventPublisher.class);

    private final RabbitTemplate rabbitTemplate;

    public FinanceEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishPaymentRecorded(TransactionModel transaction, InvoiceModel invoice) {
        PaymentRecordedEvent event = new PaymentRecordedEvent();
        event.setEventId(UUID.randomUUID().toString());
        event.setEventType("PAYMENT_RECORDED");
        event.setTransactionId(transaction.getId());
        event.setInvoiceId(transaction.getInvoiceId());
        event.setBookingId(invoice.getBookingId());
        event.setAmount(transaction.getAmount());
        event.setOccurredAt(transaction.getTransactionDate() != null ? transaction.getTransactionDate() : Instant.now());

        send(event);
    }

    public void publishInvoiceCreated(InvoiceModel invoice) {
        PaymentRecordedEvent event = new PaymentRecordedEvent();
        event.setEventId(UUID.randomUUID().toString());
        event.setEventType("INVOICE_CREATED");
        event.setInvoiceId(invoice.getId());
        event.setBookingId(invoice.getBookingId());
        event.setAmount(invoice.getTotalAmount());
        event.setOccurredAt(Instant.now());

        send(event);
    }

    private void send(PaymentRecordedEvent event) {
        try {
            rabbitTemplate.convertAndSend(
                    RabbitMqConfig.EVENTS_EXCHANGE,
                    RabbitMqConfig.PAYMENT_RECORDED_ROUTING_KEY,
                    event,
                    message -> {
                        message.getMessageProperties().setDeliveryMode(MessageDeliveryMode.PERSISTENT);
                        return message;
                    });
        } catch (AmqpException ex) {
            log.warn("Finance event {} could not be published immediately: {}", event.getEventId(), ex.getMessage());
        }
    }
}
