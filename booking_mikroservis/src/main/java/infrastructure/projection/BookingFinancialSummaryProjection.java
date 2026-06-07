package infrastructure.projection;

public interface BookingFinancialSummaryProjection {
    Integer getBookingId();
    Integer getGuestId();
    Integer getPolicyId();
    String getStatus();
    Double getBasePrice();
    Double getAddOnTotal();
    Double getFinalBookingTotal();
}
