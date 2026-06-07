package api.DTO.response.mapper;

import api.DTO.response.BookingFinancialSummaryResponseDTO;
import domain.model.BookingFinancialSummaryModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookingFinancialSummaryMapperResponse {
    BookingFinancialSummaryResponseDTO zaResponse(BookingFinancialSummaryModel summary);
}
