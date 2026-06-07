package api.DTO.request.mapper;

import api.DTO.request.GuestRequestDTO;
import domain.model.GuestModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GuestMapperRequest {
    GuestModel zaDomen(GuestRequestDTO request);
}
