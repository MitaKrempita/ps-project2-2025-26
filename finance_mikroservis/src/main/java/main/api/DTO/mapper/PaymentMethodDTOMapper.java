package main.api.DTO.mapper;

import main.api.DTO.request.PaymentMethodRequestDTO;
import main.api.DTO.response.PaymentMethodResponseDTO;
import main.domain.models.PaymentMethodModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PaymentMethodDTOMapper {
    PaymentMethodModel zaDomen(PaymentMethodRequestDTO paymentMethodRequestDTO);
    PaymentMethodResponseDTO zaResponse(PaymentMethodModel paymentMethodModel);
}
