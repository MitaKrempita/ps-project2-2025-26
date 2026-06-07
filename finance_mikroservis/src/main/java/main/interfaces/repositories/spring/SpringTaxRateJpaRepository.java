package main.interfaces.repositories.spring;

import main.interfaces.persistance.TaxRateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface SpringTaxRateJpaRepository extends JpaRepository<TaxRateEntity,Integer> {
    @Transactional
    @Modifying
    @Query("UPDATE TaxRateEntity t SET t.taxName = :taxName, t.percentage = :percentage WHERE t.id = :id")
    int updateTaxRate(@Param("id") Integer id,
                      @Param("taxName") String taxName,
                      @Param("percentage") Double percentage);
}
