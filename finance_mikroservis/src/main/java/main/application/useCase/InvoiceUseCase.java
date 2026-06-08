package main.application.useCase;

import main.application.client.dto.BookingFinancialSummaryDTO;
import main.application.client.service.BookingClientService;
import main.application.exception.BookingServiceUnavailableException;
import main.application.messaging.event.BookingChangedEvent;
import main.application.messaging.publisher.FinanceEventPublisher;
import main.domain.models.InvoiceModel;
import main.domain.models.TaxRateModel;
import main.domain.repositorys.InvoiceRepository;
import main.interfaces.projection.InvoicePaymentSummaryProjection;

import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
@RefreshScope
public class InvoiceUseCase {
    private final InvoiceRepository invoiceRepository;
    private final BookingClientService bookingClient;
    private final TaxRateUseCase taxRateUseCase;
    private final FinanceEventPublisher financeEventPublisher;

    public InvoiceUseCase(InvoiceRepository invoiceRepository, BookingClientService bookingClient, TaxRateUseCase taxRateUseCase, FinanceEventPublisher financeEventPublisher) {
        this.invoiceRepository = invoiceRepository;
        this.bookingClient = bookingClient;
        this.taxRateUseCase = taxRateUseCase;
        this.financeEventPublisher = financeEventPublisher;
    }

    public Optional<InvoiceModel> findById(Integer id) {return invoiceRepository.findById(id);}
    public List<InvoiceModel> findAll() {return invoiceRepository.findAll();}
    public InvoiceModel update(InvoiceModel invoiceModel) {return invoiceRepository.save(invoiceModel);}
    public void delete(InvoiceModel invoiceModel) {invoiceRepository.delete(invoiceModel);}

    public InvoiceModel save(InvoiceModel invoiceModel) {
        double bookingTotal;
        try{
            BookingFinancialSummaryDTO summary = bookingClient.findFinancialSummaryById(invoiceModel.getBookingId());
            if(!summary.getStatus().equalsIgnoreCase("CONFIRMED"))
            {
                throw new IllegalArgumentException("Booking nije potvrđen, ne može se napraviti invoice");
            }
            bookingTotal = summary.getFinalBookingTotal();
        }
        catch (BookingServiceUnavailableException e)
        {
            throw e;
        }
        catch (ResponseStatusException e)
        {
            throw e;
        }
      invoiceModel.setSubtotal(bookingTotal); //ovo ima smisla samo ako je 1 booking == 1 invoice, sa vise mora da se promeni
        TaxRateModel taxRateModel = taxRateUseCase.findById(invoiceModel.getTaxRateId()).orElseThrow(() -> new IllegalArgumentException("Ne postoji taxRate"));
        double tax = taxRateModel.getPercentage();
        if(tax>1) tax /= 100;
      invoiceModel.setTotalAmount(bookingTotal*(1+tax)); //  -||- i ovde za 1 booking == 1 invoice

      InvoiceModel saved = invoiceRepository.save(invoiceModel);
      financeEventPublisher.publishInvoiceCreated(saved);
      return saved;
    }
    public Double totalById(Integer id)
    {
        return invoiceRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Ne postoji invoice")).getTotalAmount();
    }
    public Optional<InvoicePaymentSummaryProjection> findPaymentSummaryByInvoiceId(Integer invoiceId) {
        return invoiceRepository.findPaymentSummaryByInvoiceId(invoiceId);
    }

    public int applyBookingEvent(BookingChangedEvent event) {
        List<InvoiceModel> invoices = invoiceRepository.findAllByBookingId(event.getBookingId());
        for (InvoiceModel invoice : invoices) {
            if (!"BOOKING_DELETED".equalsIgnoreCase(event.getEventType()) && event.getFinalBookingTotal() != null) {
                invoice.setSubtotal(event.getFinalBookingTotal());
                invoice.setTotalAmount(calculateTotalWithTax(invoice, event.getFinalBookingTotal()));
            }
            invoice.setStatus(resolveStatus(invoice.getStatus(), event));
            invoiceRepository.update(invoice);
        }
        return invoices.size();
    }

    private double calculateTotalWithTax(InvoiceModel invoice, double subtotal) {
        return taxRateUseCase.findById(invoice.getTaxRateId())
                .map(TaxRateModel::getPercentage)
                .map(tax -> tax > 1 ? tax / 100 : tax)
                .map(tax -> subtotal * (1 + tax))
                .orElse(invoice.getTotalAmount());
    }

    private String resolveStatus(String currentStatus, BookingChangedEvent event) {
        if ("BOOKING_DELETED".equalsIgnoreCase(event.getEventType())) {
            return "BOOKING_DELETED";
        }
        if ("CANCELED".equalsIgnoreCase(event.getStatus()) || "CANCELLED".equalsIgnoreCase(event.getStatus())) {
            return "BOOKING_CANCELED";
        }
        if (currentStatus == null || currentStatus.isBlank() || currentStatus.startsWith("BOOKING_")) {
            return "PENDING";
        }
        return currentStatus;
    }

}
