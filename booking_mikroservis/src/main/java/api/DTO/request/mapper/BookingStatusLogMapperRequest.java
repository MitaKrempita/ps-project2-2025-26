package api.DTO.request.mapper;

import api.DTO.request.BookingStatusLogRequestDTO;
import domain.model.BookingStatusLogModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookingStatusLogMapperRequest {
    BookingStatusLogModel zaDomen(BookingStatusLogRequestDTO requestDTO);
}
