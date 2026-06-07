package api.endpoints;

import api.DTO.request.AddOnItemRequestDTO;
import api.DTO.request.mapper.AddOnItemMapperRequest;
import api.DTO.response.AddOnItemResponseDTO;
import api.DTO.response.mapper.AddOnItemMapperResponse;
import application.useCase.AddOnItemUseCase;
import domain.model.AddOnItemModel;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings/items")
public class AddOnItemApi {
    @Autowired private AddOnItemMapperRequest requestMapper;
    @Autowired private AddOnItemMapperResponse responseMapper;
    @Autowired private AddOnItemUseCase useCase;

    @GetMapping("/bookings/{bookingId}")
    public List<AddOnItemResponseDTO> findAll(@Valid @PathVariable Integer bookingId)
    {
        return useCase.findAllByBookingId(bookingId)
                .stream()
                .map(responseMapper::zaResponse)
                .toList();
    }
    @PostMapping()
    public ResponseEntity<AddOnItemResponseDTO> save(@Valid @RequestBody AddOnItemRequestDTO addOnItemRequestDTO)
    {
        AddOnItemModel model = requestMapper.zaDomen(addOnItemRequestDTO);
        model.setId(null);
        return ResponseEntity.ok().body(responseMapper.zaResponse(useCase.save(model)));
    }
    @GetMapping("/{id}")
    public ResponseEntity<AddOnItemResponseDTO> findById(@Valid @PathVariable Integer id)
    {
        return useCase.findById(id)
                .map(responseMapper::zaResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @GetMapping("/bookings/{bookingId}/total")
    public ResponseEntity<Double> getTotal(@Valid @PathVariable Integer bookingId)
    {
        return ResponseEntity.ok().body(useCase.totalByBookingId(bookingId));
    }
}
