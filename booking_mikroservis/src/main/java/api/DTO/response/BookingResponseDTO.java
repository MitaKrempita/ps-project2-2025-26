package api.DTO.response;

import lombok.Data;
import lombok.Getter;

import java.util.Date;

@Data
public class BookingResponseDTO {
    private final int id;
    private final int unitId;
    private final int guestId;
    private final int policyId;
    private final Date startDate;
    private final Date endDate;
    private final double totalPrice;
    private final String status;
}
