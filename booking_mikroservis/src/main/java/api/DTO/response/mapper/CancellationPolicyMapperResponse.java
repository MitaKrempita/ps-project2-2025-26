package api.DTO.response.mapper;

import api.DTO.response.CancellationPolicyResponseDTO;
import domain.model.CancellationPolicyModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CancellationPolicyMapperResponse {
    CancellationPolicyResponseDTO zaResponse (CancellationPolicyModel cancellationPolicyModel);
}
