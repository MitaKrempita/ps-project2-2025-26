package main.interfaces.mappers;

import main.domain.models.TransactionModel;
import main.interfaces.persistance.TransactionEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
    public default TransactionModel zaDomen(TransactionEntity entity) {
        TransactionModel model = new TransactionModel();
        model.setId(entity.getId());
        model.setInvoiceId(entity.getInvoiceId());
        model.setPaymentMethodId(entity.getPaymentMethodId());
        model.setAmount(entity.getAmount());
        model.setTransactionDate(entity.getTransactionDate());
        return model;
    }
    TransactionEntity zaEntitet(TransactionModel transactionModel);
}
