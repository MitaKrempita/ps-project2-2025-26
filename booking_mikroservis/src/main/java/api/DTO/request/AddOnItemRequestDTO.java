package api.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class AddOnItemRequestDTO {
    @Schema(example = "1", description = "id za torku") private Integer id;

    @NotNull @Schema(example = "1", description = "id za konkretan booking") private Integer bookingId;

    @NotEmpty @Schema(example = "Dodatan Krevet", description = "naziv dodatka") private String serviceName;

    @NotNull @Positive @Schema(example = "200.50",description = "cena za dodatak") private double price;
}
