package api.DTO.response;

import lombok.Data;

@Data
public class BookingFinancialSummaryResponseDTO {
    private final Integer bookingId;
    private final Integer guestId;
    private final Integer policyId;
    private final String status;
    private final Double basePrice;
    private final Double addOnTotal;
    private final Double finalBookingTotal;
}
