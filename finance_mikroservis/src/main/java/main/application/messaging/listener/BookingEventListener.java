package main.application.messaging.listener;

import main.application.messaging.event.BookingChangedEvent;
import main.application.useCase.InvoiceUseCase;
import main.config.RabbitMqConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class BookingEventListener {
    private static final Logger log = LoggerFactory.getLogger(BookingEventListener.class);

    private final InvoiceUseCase invoiceUseCase;

    public BookingEventListener(InvoiceUseCase invoiceUseCase) {
        this.invoiceUseCase = invoiceUseCase;
    }

    @RabbitListener(queues = RabbitMqConfig.BOOKING_EVENTS_FOR_FINANCE_QUEUE)
    public void onBookingChanged(BookingChangedEvent event) {
        if (event.getBookingId() == null) {
            log.warn("Ignoring booking event {} because bookingId is missing", event.getEventId());
            return;
        }

        int updatedInvoices = invoiceUseCase.applyBookingEvent(event);
        log.info("Applied booking event {} to {} invoice(s)", event.getEventId(), updatedInvoices);
    }
}
