package api.DTO.response.mapper;

import api.DTO.response.AddOnItemResponseDTO;
import domain.model.AddOnItemModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AddOnItemMapperResponse {
    AddOnItemResponseDTO zaResponse(AddOnItemModel addOnItemModel);
}
