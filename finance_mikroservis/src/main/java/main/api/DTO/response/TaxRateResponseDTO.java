package main.api.DTO.response;


public class TaxRateResponseDTO {
    private final Integer id;
    private final String taxName;
    private final Double percentage;

    public TaxRateResponseDTO(Integer id, String taxName, Double percentage) {
        this.id = id;
        this.taxName = taxName;
        this.percentage = percentage;
    }

    public Integer getId() {
        return id;
    }

    public String getTaxName() {
        return taxName;
    }

    public Double getPercentage() {
        return percentage;
    }
}
