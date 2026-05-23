package infrastructure.mapper.entity;

import domain.model.GuestModel;
import infrastructure.persistance.GuestEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GuestMapper {
    GuestModel zaDomen(GuestEntity guestEntity);
    GuestEntity zaEntitet(GuestModel guestModel);
}
