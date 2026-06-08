package main.interfaces.mappers;

import main.domain.models.PaymentMethodModel;
import main.interfaces.persistance.PaymentMethodEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMethodMapper {
    PaymentMethodModel zaDomen(PaymentMethodEntity paymentMethodEntity);
    PaymentMethodEntity zaEntitet(PaymentMethodModel paymentMethodModel);
}
