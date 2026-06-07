package main.domain.repositorys;


import main.domain.models.PaymentMethodModel;

import java.util.List;
import java.util.Optional;

public interface PaymentMethodRepository {
    PaymentMethodModel save(PaymentMethodModel paymentMethodModel);
    PaymentMethodModel update(PaymentMethodModel paymentMethodModel);
    void delete(Integer id);
    Optional<PaymentMethodModel> findById(Integer id);
    List<PaymentMethodModel> findAll();
}
