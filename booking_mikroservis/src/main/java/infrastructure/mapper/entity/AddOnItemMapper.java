package infrastructure.mapper.entity;

import domain.model.AddOnItemModel;
import infrastructure.persistance.AddOnItemEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AddOnItemMapper {
    AddOnItemModel zaModel(AddOnItemEntity entity);
    AddOnItemEntity zaEntity(AddOnItemModel model);
}
