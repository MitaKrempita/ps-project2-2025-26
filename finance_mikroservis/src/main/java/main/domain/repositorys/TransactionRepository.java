package main.domain.repositorys;

import main.domain.models.TransactionModel;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository {
    TransactionModel save(TransactionModel transactionModel);
    TransactionModel update(TransactionModel transactionModel);
    void delete(Integer id);
    List<TransactionModel> findAll();
    Optional<TransactionModel> findById(Integer id);
}
