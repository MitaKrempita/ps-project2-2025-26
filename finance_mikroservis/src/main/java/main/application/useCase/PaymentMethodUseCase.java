package main.application.useCase;

import main.domain.models.PaymentMethodModel;
import main.domain.repositorys.PaymentMethodRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentMethodUseCase {
    private final PaymentMethodRepository repository;
    public PaymentMethodUseCase(PaymentMethodRepository repository) {
        this.repository = repository;
    }
    public PaymentMethodModel save(PaymentMethodModel paymentMethodModel) {
        return repository.save(paymentMethodModel);
    }
    public List<PaymentMethodModel> findAll() {
        return repository.findAll();
    }
    public Optional<PaymentMethodModel> findById(Integer id) {
        return repository.findById(id);
    }
    public void deleteById(Integer id) {
        repository.delete(id);
    }
    public PaymentMethodModel update(PaymentMethodModel paymentMethodModel) {
        return repository.save(paymentMethodModel);
    }
}
