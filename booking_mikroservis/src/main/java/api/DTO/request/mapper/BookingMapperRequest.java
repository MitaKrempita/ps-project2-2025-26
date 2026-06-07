package api.DTO.request.mapper;

import api.DTO.request.BookingRequestDTO;
import domain.model.BookingModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookingMapperRequest {
    BookingModel zaDomen(BookingRequestDTO bookingRequestDTO);
}
