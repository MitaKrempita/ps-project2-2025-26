package main.interfaces.mappers;

import main.domain.models.TaxRateModel;
import main.interfaces.persistance.TaxRateEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaxRateMapper {
    TaxRateModel zaModel(TaxRateEntity taxRateEntity);
    TaxRateEntity zaEntiti(TaxRateModel taxRateModel);
}
