package main.api.endpoints;

import jakarta.validation.Valid;
import main.api.DTO.mapper.TaxRateDTOMapper;
import main.api.DTO.request.TaxRateRequestDTO;
import main.api.DTO.response.TaxRateResponseDTO;
import main.application.useCase.TaxRateUseCase;
import main.domain.models.TaxRateModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tax-rates")
public class TaxRateApi {
    private final TaxRateUseCase useCase;
    private final TaxRateDTOMapper mapper;
    public TaxRateApi(TaxRateUseCase useCase, TaxRateDTOMapper mapper) {
        this.useCase = useCase;
        this.mapper = mapper;
    }
    @GetMapping("/all")
    public List<TaxRateResponseDTO> findAll() {
        return useCase.findAll()
                .stream()
                .map(mapper::zaResponse)
                .toList();
    }
    @GetMapping("/{id}")
    public ResponseEntity<TaxRateResponseDTO> findById(@PathVariable Integer id) {
        return useCase.findById(id)
                .map(mapper::zaResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping
    public ResponseEntity<TaxRateResponseDTO> create(@Valid @RequestBody TaxRateRequestDTO taxRateRequestDTO) {
        TaxRateModel model = mapper.zaDomen(taxRateRequestDTO);
        model.setId(null);
        model = useCase.save(model);
        return ResponseEntity.created(URI.create("/tax"+model.getId())).body(mapper.zaResponse(model));
    }
    @PutMapping("/{id}")
    public ResponseEntity<TaxRateResponseDTO>  update(@PathVariable Integer id ,@Valid @RequestBody TaxRateRequestDTO taxRateRequestDTO) {
        TaxRateModel model = mapper.zaDomen(taxRateRequestDTO);
        model.setId(id);
        model = useCase.update(model);
        if(model == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(mapper.zaResponse(model));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        Optional<TaxRateModel> model = useCase.findById(id);
        if(model.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        useCase.delete(id);
        return ResponseEntity.noContent().build();
    }
}
