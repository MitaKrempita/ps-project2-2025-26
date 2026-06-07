package main.api.DTO.response;

public class InvoicePaymentSummaryResponseDTO {
    private final Integer invoiceId;
    private final Double totalAmount;
    private final Double totalPaid;
    private final Double remainingAmount;

    public InvoicePaymentSummaryResponseDTO(Integer invoiceId, Double totalAmount, Double totalPaid, Double remainingAmount) {
        this.invoiceId = invoiceId;
        this.totalAmount = totalAmount;
        this.totalPaid = totalPaid;
        this.remainingAmount = remainingAmount;
    }

    public Integer getInvoiceId() {
        return invoiceId;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public Double getTotalPaid() {
        return totalPaid;
    }

    public Double getRemainingAmount() {
        return remainingAmount;
    }
}
