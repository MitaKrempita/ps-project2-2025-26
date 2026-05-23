package api.endpoints;

import api.DTO.request.BookingStatusLogRequestDTO;
import api.DTO.request.mapper.BookingStatusLogMapperRequest;
import api.DTO.response.BookingStatusLogResponseDTO;
import api.DTO.response.mapper.BookingStatusLogMapperResponse;
import application.useCase.BookingStatusLogUseCase;
import domain.model.BookingStatusLogModel;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/booking-status-logs")
public class BookingStatusLogApi {
    @Autowired BookingStatusLogMapperResponse response;
    @Autowired BookingStatusLogUseCase usecase;
    @Autowired BookingStatusLogMapperRequest request;

    @GetMapping("/all")
    public List<BookingStatusLogResponseDTO> getAllBookingStatusLogs() {
        return usecase.findAll()
                .stream()
                .map(response::zaRepsonse)
                .toList();
    }
    @GetMapping("/id/{id}")
    public ResponseEntity<BookingStatusLogResponseDTO> getBookingStatusLogById(@Valid @PathVariable int id) {
        return usecase.findById(id)
                .map(response::zaRepsonse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .build());
    }
    @PostMapping
    public ResponseEntity<BookingStatusLogResponseDTO> saveBookingStatusLog(@Valid @RequestBody BookingStatusLogRequestDTO bookingStatusLogRequestDTO) {
        BookingStatusLogModel model = request.zaDomen(bookingStatusLogRequestDTO);
        model = usecase.save(model);
        return ResponseEntity.ok().body(response.zaRepsonse(model));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBookingStatusLog(@PathVariable Integer id) {
        usecase.delete(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping
    public ResponseEntity<BookingStatusLogResponseDTO> updateBookingStatusLog(@Valid @RequestBody BookingStatusLogRequestDTO bookingStatusLogRequestDTO) {
        BookingStatusLogModel model = request.zaDomen(bookingStatusLogRequestDTO);
        model = usecase.update(model);
        return ResponseEntity.ok().body(response.zaRepsonse(model));
    }
}
