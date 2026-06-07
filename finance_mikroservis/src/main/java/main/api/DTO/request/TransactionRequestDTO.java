package main.api.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.Instant;

@Data
public class TransactionRequestDTO {
    @Schema(example = "1",description = "id tranzakcije") private Integer id;
    @Schema(example = "1",description = "id invojsa") private Integer invoiceId;
    @Schema(example = "1",description = "id platne metode")private Integer paymentMethodId;
    @Schema(example = "200",description = "velicina tranzakcije")private Double amount;
    @Schema(example = "2026-03-23T11:00:00",description = "datum kreiranja tranzakcije")private Instant transactionDate;
}
