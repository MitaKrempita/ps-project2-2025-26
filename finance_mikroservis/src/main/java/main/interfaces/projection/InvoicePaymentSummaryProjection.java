package main.interfaces.projection;

public interface InvoicePaymentSummaryProjection {
    Integer getInvoiceId();
    Double getTotalAmount();
    Double getTotalPaid();
    Double getRemainingAmount();
}

