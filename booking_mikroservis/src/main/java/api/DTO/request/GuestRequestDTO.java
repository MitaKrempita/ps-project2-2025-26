package api.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GuestRequestDTO {
    @Schema(example = "1",description = "id za guest-a")
    private Integer id;
    @NotNull
    @Schema(example = "Mila", description = "Ime gosta")
    private String firstName;
    @NotNull
    @Schema(example = "Nikolic", description = "Prezime gosta")
    private String lastName;
    @NotNull
    @Schema(example = "mila@example.com",description = "Email adresa gosta, unique")
    private String email;
    @NotNull
    @Schema(example = "+381601234567",description = "Broj telefona gosta, unique")
    private String telefon;
}
