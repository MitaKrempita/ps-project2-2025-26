package main.interfaces.repositories.spring;

import main.interfaces.persistance.InvoiceEntity;
import main.interfaces.projection.InvoicePaymentSummaryProjection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

public interface SpringInvoiceJpaRepository extends JpaRepository<InvoiceEntity,Integer> {

    @Transactional
    @Modifying
    @Query("UPDATE InvoiceEntity i SET i.subtotal = :subtotal, i.totalAmount = :totalAmount, i.status = :status WHERE i.id = :id")
    int updateInvoice(@Param("id") Integer id,
                      @Param("subtotal") Double subtotal,
                      @Param("totalAmount") Double totalAmount,
                      @Param("status") String status);

    List<InvoiceEntity> findByBookingId(Integer bookingId);

    List<InvoiceEntity> findAllByBookingId(Integer bookingId);

    @Query("SELECT i FROM InvoiceEntity i JOIN TransactionEntity t ON i.id = t.invoiceId")
    List<InvoiceEntity> findInvoicesWithTransactions();

    @Query("SELECT i.id as invoiceId, i.totalAmount as totalAmount," 
             +"(SUM(t.amount), 0) as totalPaid, i.totalAmount - COALESCE(SUM(t.amount), 0)"
             +"as remainingAmount FROM InvoiceEntity i LEFT JOIN TransactionEntity t ON i.id = t.invoiceId "
             +"WHERE i.id = :invoiceId GROUP BY i.id, i.totalAmount")
    Optional<InvoicePaymentSummaryProjection> findPaymentSummaryByInvoiceId(@Param("invoiceId") Integer invoiceId);

}

