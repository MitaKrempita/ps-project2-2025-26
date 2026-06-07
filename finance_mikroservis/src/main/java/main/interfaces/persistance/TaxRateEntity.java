package main.interfaces.persistance;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Table(name = "tax_rates")
@Entity
public class TaxRateEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
    @NotNull @Column(name = "tax_name") private String taxName;
    @NotNull @Column(name = "percentage") private Double percentage;

    @OneToMany(mappedBy = "taxRate", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<InvoiceEntity> invoices;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTaxName() {
        return taxName;
    }

    public void setTaxName(String taxName) {
        this.taxName = taxName;
    }

    public Double getPercentage() {
        return percentage;
    }

    public void setPercentage(Double percentage) {
        this.percentage = percentage;
    }

    public List<InvoiceEntity> getInvoices() {
        return invoices;
    }

    public void setInvoices(List<InvoiceEntity> invoices) {
        this.invoices = invoices;
    }
}
