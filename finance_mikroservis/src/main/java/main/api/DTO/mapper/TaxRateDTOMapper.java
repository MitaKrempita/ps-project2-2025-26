package main.api.DTO.mapper;

import main.api.DTO.request.TaxRateRequestDTO;
import main.api.DTO.response.TaxRateResponseDTO;
import main.domain.models.TaxRateModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaxRateDTOMapper {
    TaxRateModel zaDomen(TaxRateRequestDTO taxRateRequestDTO);
    TaxRateResponseDTO zaResponse(TaxRateModel taxRateModel);
}
