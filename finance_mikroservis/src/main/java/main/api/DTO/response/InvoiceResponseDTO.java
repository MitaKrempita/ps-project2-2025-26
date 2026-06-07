package main.api.DTO.response;

public class InvoiceResponseDTO {
    private final Integer id;
    private final Integer bookingId;
    private final Integer taxRateId;
    private final Double subtotal;
    private final Double totalAmount;
    private final String status;

    public InvoiceResponseDTO(Integer id, Integer bookingId, Integer taxRateId, Double subtotal, Double totalAmount, String status) {
        this.id = id;
        this.bookingId = bookingId;
        this.taxRateId = taxRateId;
        this.subtotal = subtotal;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public Integer getBookingId() {
        return bookingId;
    }

    public Integer getTaxRateId() {
        return taxRateId;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }
}
