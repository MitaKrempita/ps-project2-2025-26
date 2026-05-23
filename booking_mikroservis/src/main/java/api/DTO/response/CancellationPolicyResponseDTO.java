package api.DTO.response;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CancellationPolicyResponseDTO {
    private Integer id;
    private String policyName;
    private Integer refundPercentage;

    public CancellationPolicyResponseDTO(Integer id, String policyName, Integer refundPercentage) {
        this.id = id;
        this.policyName = policyName;
        this.refundPercentage = refundPercentage;
    }
}
