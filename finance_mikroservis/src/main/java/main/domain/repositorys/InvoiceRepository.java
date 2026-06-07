package main.domain.repositorys;

import main.domain.models.InvoiceModel;
import main.interfaces.projection.InvoicePaymentSummaryProjection;

import java.util.List;
import java.util.Optional;

public interface InvoiceRepository {
    InvoiceModel save(InvoiceModel invoiceModel);
    Optional<InvoiceModel> findById(Integer id);
    List<InvoiceModel> findAll();
    InvoiceModel update(InvoiceModel invoiceModel);
    void delete(InvoiceModel invoiceModel);
    List<InvoiceModel> findAllByBookingId (Integer bookingId);
    Optional<InvoicePaymentSummaryProjection> findPaymentSummaryByInvoiceId(Integer invoiceId);


}
