package main.interfaces.repositories.spring;

import lombok.Data;
import main.interfaces.persistance.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

public interface SpringTransactionJpaRepository extends JpaRepository<TransactionEntity,Integer> {
    @Transactional
    @Modifying
    @Query("UPDATE TransactionEntity t SET t.invoiceId = :invoiceId, t.paymentMethodId = :paymentMethodId, t.amount = :amount, t.transactionDate = :transactionDate WHERE t.id = :id")
    int updateTransaction(@Param("id") Integer id,
                          @Param("invoiceId") Integer invoiceId,
                          @Param("paymentMethodId") Integer paymentMethodId,
                          @Param("amount") Double amount,
                          @Param("transactionDate") Instant transactionDate);
}
