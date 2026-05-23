package main.api.DTO.response;

import java.time.Instant;

public class TransactionResponseDTO {
    private final Integer id;
    private final Integer invoiceId;
    private final Integer paymentMethodId;
    private final Double amount;
    private final Instant transactionDate;

    public TransactionResponseDTO(Integer id, Integer invoiceId, Integer paymentMethodId, Double amount, Instant transactionDate) {
        this.id = id;
        this.invoiceId = invoiceId;
        this.paymentMethodId = paymentMethodId;
        this.amount = amount;
        this.transactionDate = transactionDate;
    }

    public Integer getId() {
        return id;
    }

    public Integer getInvoiceId() {
        return invoiceId;
    }

    public Integer getPaymentMethodId() {
        return paymentMethodId;
    }

    public Double getAmount() {
        return amount;
    }

    public Instant getTransactionDate() {
        return transactionDate;
    }
}
