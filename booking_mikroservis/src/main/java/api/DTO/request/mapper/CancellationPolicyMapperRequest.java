package api.DTO.request.mapper;

import api.DTO.request.CancellationPolicyRequestDTO;
import domain.model.CancellationPolicyModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CancellationPolicyMapperRequest {
    CancellationPolicyModel zaDomen(CancellationPolicyRequestDTO cancellationPolicyRequestDTO);
}
