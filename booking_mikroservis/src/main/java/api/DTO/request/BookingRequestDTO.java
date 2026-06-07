package api.DTO.request;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class BookingRequestDTO {

    @Schema(example = "1",description = "id za torku")
    private Integer id;
    @NotNull
    @Schema(example = "101",description = "id za unit na koji se misli")
    private Integer unitId;
    @NotNull
    @Schema(example = "1",description = "id za guest-a koji vrsi booking")
    private Integer guestId;
    @Schema(example = "1",description = "id za polisu koja je nad bookingom")
    private Integer policyId;
    @NotNull
    @Schema(example = "2026-03-20T14:00:00",description = "datum pocetka booking")
    private Date startDate;
    @NotNull
    @Schema(example = "2026-03-23T11:00:00",description = "datum zavrsetka bookinga")
    private Date endDate;
    @NotNull
    @Positive
    @Schema(example = "180",description = "totalna cena sa uracunatim dodacima taksama itd")
    private Integer totalPrice;
    @NotEmpty
    @Schema(example = "PENDING",description = "u kom stanju je booking npr. Zakazan itd.")
    private String status;
}
