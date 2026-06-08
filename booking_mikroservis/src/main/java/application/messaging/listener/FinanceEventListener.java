package application.messaging.listener;

import application.messaging.event.PaymentRecordedEvent;
import application.useCase.BookingStatusLogUseCase;
import domain.model.BookingStatusLogModel;
import infrastructure.config.RabbitMqConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class FinanceEventListener {
    private static final Logger log = LoggerFactory.getLogger(FinanceEventListener.class);

    private final BookingStatusLogUseCase bookingStatusLogUseCase;

    public FinanceEventListener(BookingStatusLogUseCase bookingStatusLogUseCase) {
        this.bookingStatusLogUseCase = bookingStatusLogUseCase;
    }

    @RabbitListener(queues = RabbitMqConfig.FINANCE_EVENTS_FOR_BOOKING_QUEUE)
    public void onPaymentRecorded(PaymentRecordedEvent event) {
        if (event.getBookingId() == null) {
            log.warn("Ignoring payment event {} because bookingId is missing", event.getEventId());
            return;
        }

        BookingStatusLogModel logModel = new BookingStatusLogModel();
        logModel.setBookingId(event.getBookingId());
        String eventType = event.getEventType() == null || event.getEventType().isBlank()
                ? "PAYMENT_RECORDED"
                : event.getEventType();
        logModel.setOldStatus("PAYMENT_PENDING");
        logModel.setNewStatus(eventType);
        logModel.setChangedAt(event.getOccurredAt() != null ? event.getOccurredAt() : Instant.now());
        bookingStatusLogUseCase.save(logModel);
        log.info("Recorded payment event {} for booking {}", event.getEventId(), event.getBookingId());
    }
}
