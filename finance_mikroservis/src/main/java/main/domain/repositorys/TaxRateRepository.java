package main.domain.repositorys;


import main.domain.models.TaxRateModel;

import java.util.List;
import java.util.Optional;

public interface TaxRateRepository {
    TaxRateModel save(TaxRateModel taxRateModel);
    TaxRateModel update(TaxRateModel taxRateModel);
    void delete(Integer id);
    List<TaxRateModel> findAll();
    Optional<TaxRateModel> findById(Integer id);
}
