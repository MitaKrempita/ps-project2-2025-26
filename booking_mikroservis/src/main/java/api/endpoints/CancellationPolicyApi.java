package api.endpoints;

import jakarta.validation.Valid;
import api.DTO.request.CancellationPolicyRequestDTO;
import api.DTO.request.mapper.CancellationPolicyMapperRequest;
import api.DTO.response.CancellationPolicyResponseDTO;
import api.DTO.response.mapper.CancellationPolicyMapperResponse;
import application.useCase.CancellationPolicyUseCase;
import domain.model.CancellationPolicyModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/cancellation-policies")
public class CancellationPolicyApi {

    @Autowired
    private CancellationPolicyMapperResponse cancellationPolicyMapperResponse;

    @Autowired
    private CancellationPolicyMapperRequest cancellationPolicyMapperRequest;

    @Autowired
    private CancellationPolicyUseCase cancellationPolicyUseCase;

    @PostMapping
    public ResponseEntity<CancellationPolicyResponseDTO> save(
            @Valid @RequestBody CancellationPolicyRequestDTO cancellationPolicyRequestDTO) {

        CancellationPolicyModel model = cancellationPolicyMapperRequest.zaDomen(cancellationPolicyRequestDTO);
        model.setId(null);
        model = cancellationPolicyUseCase.save(model);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cancellationPolicyMapperResponse.zaResponse(model));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CancellationPolicyResponseDTO> update(
            @Valid @RequestBody CancellationPolicyRequestDTO cancellationPolicyRequestDTO,
            @PathVariable Integer id) {

        Optional<CancellationPolicyModel> existing = cancellationPolicyUseCase.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        CancellationPolicyModel model = cancellationPolicyMapperRequest.zaDomen(cancellationPolicyRequestDTO);
        model.setId(id);
        model = cancellationPolicyUseCase.update(model);

        return ResponseEntity.ok(cancellationPolicyMapperResponse.zaResponse(model));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        Optional<CancellationPolicyModel> existing = cancellationPolicyUseCase.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        try {
            cancellationPolicyUseCase.delete(id);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CancellationPolicyResponseDTO> findById(@PathVariable Integer id) {
        Optional<CancellationPolicyModel> existing = cancellationPolicyUseCase.findById(id);
        return existing.isPresent()
                ? ResponseEntity.ok(cancellationPolicyMapperResponse.zaResponse(existing.get()))
                : ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}