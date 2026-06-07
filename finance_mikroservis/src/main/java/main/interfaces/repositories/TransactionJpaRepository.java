package main.interfaces.repositories;

import main.domain.models.TransactionModel;
import main.domain.repositorys.TransactionRepository;
import main.interfaces.mappers.TransactionMapper;
import main.interfaces.persistance.TransactionEntity;
import main.interfaces.repositories.spring.SpringTransactionJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TransactionJpaRepository implements TransactionRepository {
    private final SpringTransactionJpaRepository repository;
    private final TransactionMapper mapper;
    public TransactionJpaRepository(SpringTransactionJpaRepository repository, TransactionMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }
    @Override
    public TransactionModel save(TransactionModel transactionModel) {
        TransactionEntity entity = mapper.zaEntitet(transactionModel);
        entity = repository.save(entity);
        return mapper.zaDomen(entity);
    }

    @Override
    public TransactionModel update(TransactionModel transactionModel) {
        TransactionEntity entity = mapper.zaEntitet(transactionModel);
        repository.updateTransaction(entity.getId()
                ,entity.getInvoiceId()
                ,entity.getPaymentMethodId()
                ,entity.getAmount()
                ,entity.getTransactionDate());
        return transactionModel;
    }

    @Override
    public void delete(Integer id) {
            repository.deleteById(id);
    }

    @Override
    public List<TransactionModel> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::zaDomen)
                .toList();
    }

    @Override
    public Optional<TransactionModel> findById(Integer id) {
        return repository.findById(id).map(mapper::zaDomen);
    }
}
