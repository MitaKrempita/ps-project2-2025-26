package api.endpoints;

import jakarta.validation.Valid;
import api.DTO.request.GuestRequestDTO;
import api.DTO.response.GuestResponseDTO;
import application.useCase.GuestUseCase;
import domain.model.GuestModel;
import api.DTO.request.mapper.GuestMapperRequest;
import api.DTO.response.mapper.GuestMapperResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guests")
public class GuestApi {

    @Autowired private GuestMapperRequest guestMapperRequest;
    @Autowired private GuestMapperResponse guestMapperResponse;
    @Autowired private GuestUseCase guestUseCase;

    @GetMapping("/all")
    public ResponseEntity<List<GuestResponseDTO>> getAllGuests() {
        List<GuestResponseDTO> guests = guestUseCase.getAllGuests()
                .stream()
                .map(guestMapperResponse::zaResponse)
                .toList();
        return ResponseEntity.ok(guests);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GuestResponseDTO> getGuestById(@PathVariable int id) {
        GuestModel guest = guestUseCase.getGuestById(id);
        if (guest == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(guestMapperResponse.zaResponse(guest));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<GuestResponseDTO> getGuestByEmail(@PathVariable String email) {
        GuestModel guest = guestUseCase.getGuestByEmail(email);
        if (guest == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(guestMapperResponse.zaResponse(guest));
    }

    @GetMapping("/telefon/{telefon}")
    public ResponseEntity<GuestResponseDTO> getGuestByTelefon(@PathVariable String telefon) {
        GuestModel guest = guestUseCase.getGuestByTelefon(telefon);
        if (guest == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(guestMapperResponse.zaResponse(guest));
    }

    @PostMapping
    public ResponseEntity<GuestResponseDTO> saveGuest(@Valid @RequestBody GuestRequestDTO guestRequestDTO) {
        GuestModel model = guestMapperRequest.zaDomen(guestRequestDTO);
        model.setId(null);
        GuestModel guestModel = guestUseCase.saveGuest(model);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(guestMapperResponse.zaResponse(guestModel));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GuestResponseDTO> updateGuest(@PathVariable Integer id,
                                                        @Valid @RequestBody GuestRequestDTO guestRequestDTO) {
        GuestModel model = guestMapperRequest.zaDomen(guestRequestDTO);
        model.setId(id);
        GuestModel guestModel = guestUseCase.updateGuest(model);
        return ResponseEntity.ok(guestMapperResponse.zaResponse(guestModel));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGuestById(@PathVariable int id) {
        guestUseCase.deleteGuestById(id);
        return ResponseEntity.noContent().build();
    }
}