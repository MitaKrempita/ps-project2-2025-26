package main.api.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class PaymentMethodRequestDTO {
    @Schema(example = "1",description = "id za nacin placanja") private Integer id;
    @Schema(example = "AmericanExpress",description = "naziv metode placanja") @NotEmpty private String methodName;
    @Schema(example = "true",description = "da li je aktivan") @NotNull private Boolean active;

    public PaymentMethodRequestDTO(Integer id, String methodName, boolean active) {
        this.id = id;
        this.methodName = methodName;
        this.active = active;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMethodName() {
        return methodName;
    }

    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }
    public Boolean getActive() {
        return active;
    }
    public void setActive(Boolean active) {
        this.active = active;
    }

}
