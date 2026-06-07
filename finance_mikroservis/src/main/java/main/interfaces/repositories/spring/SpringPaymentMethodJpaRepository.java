package main.interfaces.repositories.spring;

import main.interfaces.persistance.PaymentMethodEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface SpringPaymentMethodJpaRepository extends JpaRepository<PaymentMethodEntity,Integer> {
    @Transactional
    @Modifying
    @Query("UPDATE PaymentMethodEntity p SET p.methodName = :methodName, p.active = :active WHERE p.id = :id")
    int updatePaymentMethod(@Param("id") Integer id,
                            @Param("methodName") String methodName,
                            @Param("active") Boolean active);
}
