package api.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CancellationPolicyRequestDTO {
    @Schema(example = "1",description = "id otkazne polise")
    private Integer id;
    @NotNull
    @Schema(example = "Free 48h",description = "naziv polise")
    private String policyName;
    @NotNull
    @Schema(example = "100",description = "procenat refundacije za otkaz")
    private Integer refundPercentage;
}
