package main.api.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import jdk.jfr.Percentage;
import lombok.Data;

@Data
public class TaxRateRequestDTO {
    @Schema(example = "1",description = "id porezne rate")private Integer id;
    @Schema(example = "Samohrana majka", description = "naziv porezne rate") @NotEmpty private String taxName;
    @Schema(example = "250",description = "procenat porezne marze") @Positive @NotNull private Double percentage;
}
