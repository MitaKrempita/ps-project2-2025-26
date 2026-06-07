package main.application.useCase;

import main.domain.models.TaxRateModel;
import main.domain.repositorys.TaxRateRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaxRateUseCase {
    private final TaxRateRepository repository;
    public TaxRateUseCase(TaxRateRepository repository) {
        this.repository = repository;
    }

    public TaxRateModel save(TaxRateModel taxRateModel) {
        return repository.save(taxRateModel);
    }
    public TaxRateModel update(TaxRateModel taxRateModel) {
        return repository.update(taxRateModel);
    }
    public Optional<TaxRateModel> findById(Integer id) {
        return repository.findById(id);
    }
    public List<TaxRateModel> findAll() {
        return repository.findAll();
    }
    public void delete(Integer id) {
        repository.delete(id);
    }
}
