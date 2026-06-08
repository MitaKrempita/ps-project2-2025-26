package api.DTO.response.mapper;

import api.DTO.response.BookingResponseDTO;
import domain.model.BookingModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookingMapperResponse {
    BookingResponseDTO zaResponse(BookingModel booking);

}
