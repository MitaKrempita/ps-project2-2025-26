package main.api.DTO.response;

public class PaymentMethodResponseDTO {
    private final Integer id;
    private final String methodName;
    private final Boolean active;

    public PaymentMethodResponseDTO(Integer id, String methodName, Boolean active) {
        this.id = id;
        this.methodName = methodName;
        this.active = active;
    }

    public Integer getId() {
        return id;
    }

    public String getMethodName() {
        return methodName;
    }

    public Boolean getActive() {
        return active;
    }
}
