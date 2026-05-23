package api.endpoints;

import application.useCase.AddOnItemUseCase;
import jakarta.validation.Valid;
import api.DTO.request.BookingRequestDTO;
import api.DTO.response.BookingFinancialSummaryResponseDTO;
import api.DTO.response.BookingResponseDTO;
import application.useCase.BookingUseCase;
import domain.model.BookingModel;
import api.DTO.request.mapper.BookingMapperRequest;
import api.DTO.response.mapper.BookingFinancialSummaryMapperResponse;
import api.DTO.response.mapper.BookingMapperResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bookings")
public class BookingApi {
    @Autowired private BookingMapperRequest bookingMapperRequest;
    @Autowired private BookingMapperResponse bookingMapperResponse;
    @Autowired private BookingFinancialSummaryMapperResponse bookingFinancialSummaryMapperResponse;
    @Autowired
    private BookingUseCase bookingUseCase;
    @Autowired private AddOnItemUseCase addOnItemUseCase;

    @GetMapping("/all")
    public List<BookingResponseDTO> getAllBookings()
    {
        return bookingUseCase.findAllBookings()
                .stream()
                .map(bookingMapperResponse::zaResponse)
                .toList();
    }
    @GetMapping("/{id}")
    public ResponseEntity<BookingResponseDTO> getBookingById(@PathVariable int id)
    {
        return bookingUseCase.findBookingById(id)
                .map(bookingMapperResponse::zaResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
    @GetMapping("/guest/{guestId}")
    public List<BookingResponseDTO> getBookingByGuestId(@PathVariable int guestId)
    {
       return  bookingUseCase.findAllBookingsByGuestId(guestId)
                .stream()
                .map(bookingMapperResponse::zaResponse)
                .toList();
    }
    @PostMapping
    public ResponseEntity<BookingResponseDTO> createBooking(@Valid @RequestBody BookingRequestDTO bookingRequestDTO)
    {
        BookingModel bookingModel = bookingMapperRequest.zaDomen(bookingRequestDTO);
        bookingModel.setId(null);
        BookingModel saved = bookingUseCase.createBooking(bookingModel);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookingMapperResponse.zaResponse(saved));
    }
    @PutMapping("/{id}")
    public ResponseEntity<BookingResponseDTO> updateBooking(@PathVariable Integer id,
            @Valid @RequestBody BookingRequestDTO bookingRequestDTO)
    {
        if (!bookingUseCase.findBookingById(id).isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BookingModel bookingModel = bookingMapperRequest.zaDomen(bookingRequestDTO);
        bookingModel.setId(id);
        bookingModel = bookingUseCase.updateBooking(bookingModel);
        return ResponseEntity.ok()
                .body(bookingMapperResponse.zaResponse(bookingModel));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable int id)
    {
        Optional<BookingModel> booking = bookingUseCase.findBookingById(id);
        if(booking.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        bookingUseCase.deleteBooking(booking.get());
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{id}/totalprice")
    public Double  totalPrice(@PathVariable Integer id)
    {
       return bookingUseCase.totalPrice(id);
    }
    @GetMapping("/{id}/financial-summary")
    public ResponseEntity<BookingFinancialSummaryResponseDTO> getFinancialSummary(@PathVariable Integer id)
    {
        return bookingUseCase.findFinancialSummaryByBookingId(id)
                .map(bookingFinancialSummaryMapperResponse::zaResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}
