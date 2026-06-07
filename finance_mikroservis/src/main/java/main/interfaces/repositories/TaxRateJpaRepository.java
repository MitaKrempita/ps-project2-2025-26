package main.interfaces.repositories;

import main.domain.models.TaxRateModel;
import main.domain.repositorys.TaxRateRepository;
import main.interfaces.mappers.TaxRateMapper;
import main.interfaces.persistance.TaxRateEntity;
import main.interfaces.repositories.spring.SpringTaxRateJpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class TaxRateJpaRepository implements TaxRateRepository {
    private final SpringTaxRateJpaRepository repositories;
    private final TaxRateMapper mapper;
    public TaxRateJpaRepository(SpringTaxRateJpaRepository repositories, TaxRateMapper mapper) {
        this.repositories = repositories;
        this.mapper = mapper;
    }

    @Override
    public TaxRateModel save(TaxRateModel taxRateModel) {
        TaxRateEntity entity = mapper.zaEntiti(taxRateModel);
        entity = repositories.save(entity);
        return mapper.zaModel(entity);
    }

    @Transactional
    @Override
    public TaxRateModel update(TaxRateModel taxRateModel) {
        Optional<TaxRateEntity> existing = repositories.findById(taxRateModel.getId());
        if (existing.isEmpty()) {
            return null;
        }
        repositories.updateTaxRate(
                taxRateModel.getId(),
                taxRateModel.getTaxName(),
                taxRateModel.getPercentage()
        );
        return mapper.zaModel(repositories.findById(taxRateModel.getId()).get());
    }

    @Override
    public void delete(Integer id) {
            repositories.deleteById(id);
    }

    @Override
    public List<TaxRateModel> findAll() {
        return repositories.findAll()
                .stream()
                .map(mapper::zaModel)
                .toList();
    }

    @Override
    public Optional<TaxRateModel> findById(Integer id) {
        return repositories.findById(id).map(mapper::zaModel);
    }
}
