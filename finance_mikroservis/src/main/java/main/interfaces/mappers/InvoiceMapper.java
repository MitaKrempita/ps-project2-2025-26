package main.interfaces.mappers;

import main.domain.models.InvoiceModel;
import main.interfaces.persistance.InvoiceEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface InvoiceMapper {
    InvoiceModel  zaDomen(InvoiceEntity invoiceEntity);
    InvoiceEntity zaEntitet(InvoiceModel invoiceModel);
}
