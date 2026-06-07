package main.application.client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class BookingFinancialSummaryDTO {
    private Integer bookingId;
    private Integer guestId;
    private Integer policyId;
    private String status;
    private Double basePrice;
    private Double addOnTotal;
    private Double finalBookingTotal;
}
