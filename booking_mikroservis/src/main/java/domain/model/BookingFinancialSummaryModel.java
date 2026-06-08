package domain.model;

public class BookingFinancialSummaryModel {
    private Integer bookingId;
    private Integer guestId;
    private Integer policyId;
    private String status;
    private Double basePrice;
    private Double addOnTotal;
    private Double finalBookingTotal;

    public Integer getBookingId() {
        return bookingId;
    }

    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }

    public Integer getGuestId() {
        return guestId;
    }

    public void setGuestId(Integer guestId) {
        this.guestId = guestId;
    }

    public Integer getPolicyId() {
        return policyId;
    }

    public void setPolicyId(Integer policyId) {
        this.policyId = policyId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(Double basePrice) {
        this.basePrice = basePrice;
    }

    public Double getAddOnTotal() {
        return addOnTotal;
    }

    public void setAddOnTotal(Double addOnTotal) {
        this.addOnTotal = addOnTotal;
    }

    public Double getFinalBookingTotal() {
        return finalBookingTotal;
    }

    public void setFinalBookingTotal(Double finalBookingTotal) {
        this.finalBookingTotal = finalBookingTotal;
    }
}
