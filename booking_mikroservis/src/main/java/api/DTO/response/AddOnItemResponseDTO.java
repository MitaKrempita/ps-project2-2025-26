package api.DTO.response;

import lombok.Data;

@Data
public class AddOnItemResponseDTO {
    private final int id;
    private final int bookingId;
    private final String serviceName;
    private final double price;
}
