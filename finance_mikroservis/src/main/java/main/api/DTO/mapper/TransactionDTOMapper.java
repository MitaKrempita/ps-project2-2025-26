package main.api.DTO.mapper;

import main.api.DTO.request.TransactionRequestDTO;
import main.api.DTO.response.TransactionResponseDTO;
import main.domain.models.TransactionModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransactionDTOMapper {
    TransactionModel zaDomen(TransactionRequestDTO transactionRequestDTO);
    TransactionResponseDTO zaResponse(TransactionModel transactionModel);
}
