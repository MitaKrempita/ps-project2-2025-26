package infrastructure.mapper.entity;

import domain.model.CancellationPolicyModel;
import infrastructure.persistance.CancellationPolicyEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CancellationPolicyMapper {
    CancellationPolicyModel zaDomen(CancellationPolicyEntity cancellationPolicyEntity);
    CancellationPolicyEntity zaEntity(CancellationPolicyModel cancellationPolicyModel);
}
