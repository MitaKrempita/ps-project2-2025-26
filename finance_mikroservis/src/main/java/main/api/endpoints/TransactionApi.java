package main.api.endpoints;

import jakarta.validation.Valid;
import main.api.DTO.mapper.TransactionDTOMapper;
import main.api.DTO.response.TransactionResponseDTO;
import main.application.useCase.TransactionUseCase;
import main.domain.models.TransactionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/transactions")
public class TransactionApi {
    private final TransactionDTOMapper mapper;
    private final TransactionUseCase useCase;

    public TransactionApi(TransactionDTOMapper mapper, TransactionUseCase useCase) {
        this.mapper = mapper;
        this.useCase = useCase;
    }
    @GetMapping("/all")
    public List<TransactionResponseDTO> findAll() {
        return useCase.findAll()
                .stream()
                .map(mapper::zaResponse)
                .toList();
    }
    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponseDTO> findById(@PathVariable Integer id) {
        return useCase.findById(id)
                .map(mapper::zaResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
    @PostMapping
    public ResponseEntity<TransactionResponseDTO> save(@Valid @RequestBody TransactionModel transactionModel) {
        transactionModel.setId(null);
        transactionModel = useCase.save(transactionModel);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapper.zaResponse(transactionModel));
    }
    @PutMapping("/{id}")
    public ResponseEntity<TransactionResponseDTO> update(@PathVariable Integer id,@Valid @RequestBody TransactionModel transactionModel) {
        transactionModel.setId(id);
        transactionModel = useCase.update(transactionModel);
        return ResponseEntity.ok()
                .body(mapper.zaResponse(transactionModel));
    }
    @DeleteMapping
    public ResponseEntity<Void> delete(@RequestParam Integer id) {
        Optional<TransactionModel> transactionModel = useCase.findById(id);
        if(transactionModel.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        useCase.delete(id);
        return ResponseEntity.ok().build();
    }
}
