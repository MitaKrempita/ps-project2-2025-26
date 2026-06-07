package api.DTO.request.mapper;

import api.DTO.request.AddOnItemRequestDTO;
import domain.model.AddOnItemModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AddOnItemMapperRequest {
    AddOnItemModel zaDomen(AddOnItemRequestDTO addOnItemRequestDTO);
}
