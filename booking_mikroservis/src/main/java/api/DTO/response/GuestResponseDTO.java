package api.DTO.response;

import lombok.Getter;

@Getter
public class GuestResponseDTO {
    private final int id;
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String telefon;

    public GuestResponseDTO(int id, String firstName, String lastName, String email, String telefon) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.telefon = telefon;
    }
}
