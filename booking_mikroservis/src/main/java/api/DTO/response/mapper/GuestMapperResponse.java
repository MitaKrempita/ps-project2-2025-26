package api.DTO.response.mapper;

import api.DTO.response.GuestResponseDTO;
import domain.model.GuestModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GuestMapperResponse {
    GuestResponseDTO zaResponse(GuestModel guest);
}
