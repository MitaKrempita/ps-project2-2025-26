package main.interfaces.repositories;

import main.domain.models.PaymentMethodModel;
import main.domain.repositorys.PaymentMethodRepository;
import main.interfaces.mappers.PaymentMethodMapper;
import main.interfaces.persistance.PaymentMethodEntity;
import main.interfaces.repositories.spring.SpringPaymentMethodJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PaymentMethodJpaRepository implements PaymentMethodRepository {
    private final SpringPaymentMethodJpaRepository repository;
    private final PaymentMethodMapper mapper;

    public PaymentMethodJpaRepository(SpringPaymentMethodJpaRepository repository, PaymentMethodMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public PaymentMethodModel save(PaymentMethodModel paymentMethodModel) {
        PaymentMethodEntity entity = mapper.zaEntitet(paymentMethodModel);
        entity = repository.save(entity);
        return mapper.zaDomen(entity);
    }

    @Override
    public PaymentMethodModel update(PaymentMethodModel model) {
        repository.updatePaymentMethod(
                model.getId(),
                model.getMethodName(),
                model.getActive()
        );
        PaymentMethodEntity entity = repository.findById(model.getId()).orElse(null);
        return  mapper.zaDomen(entity);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<PaymentMethodModel> findById(Integer id) {
        return repository.findById(id).map(mapper::zaDomen);
    }

    @Override
    public List<PaymentMethodModel> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::zaDomen)
                .toList();
    }
}
