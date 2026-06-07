package main.api.endpoints;

import jakarta.validation.Valid;
import main.api.DTO.mapper.PaymentMethodDTOMapper;
import main.api.DTO.request.PaymentMethodRequestDTO;
import main.api.DTO.response.PaymentMethodResponseDTO;
import main.application.useCase.PaymentMethodUseCase;
import main.domain.models.PaymentMethodModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/payment-methods")
public class PaymentMethodApi {
    private final PaymentMethodUseCase useCase;
    private final PaymentMethodDTOMapper mapper;

    public PaymentMethodApi(PaymentMethodUseCase useCase, PaymentMethodDTOMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }
    @GetMapping("/all")
    public List<PaymentMethodResponseDTO> findAll() {
        return useCase.findAll()
                .stream()
                .map(mapper::zaResponse)
                .toList();
    }
    @GetMapping("/{id}")
    public ResponseEntity<PaymentMethodResponseDTO> findById(@PathVariable Integer id) {
        return useCase.findById(id)
                .map(mapper::zaResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping
    public ResponseEntity<PaymentMethodResponseDTO> create(@Valid @RequestBody PaymentMethodRequestDTO paymentMethodRequestDTO) {
        PaymentMethodModel model = mapper.zaDomen(paymentMethodRequestDTO);
        model.setId(null);
        model = useCase.save(model);
        return ResponseEntity.created(URI.create("/payment/" + model.getId()))
                .body(mapper.zaResponse(model));
    }
    @PutMapping("/{id}")
    public ResponseEntity<PaymentMethodResponseDTO> update(@PathVariable Integer id,@Valid @RequestBody PaymentMethodRequestDTO paymentMethodRequestDTO) {
        PaymentMethodModel model = mapper.zaDomen(paymentMethodRequestDTO);
        model.setId(id);
        model = useCase.update(model);
        return ResponseEntity.ok(mapper.zaResponse(model));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        Optional<PaymentMethodModel> model = useCase.findById(id);
        if (model.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        useCase.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
