package api.DTO.response.mapper;

import api.DTO.response.BookingStatusLogResponseDTO;
import domain.model.BookingStatusLogModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookingStatusLogMapperResponse {
    BookingStatusLogResponseDTO zaRepsonse(BookingStatusLogModel bookingStatusLogModel);
}
