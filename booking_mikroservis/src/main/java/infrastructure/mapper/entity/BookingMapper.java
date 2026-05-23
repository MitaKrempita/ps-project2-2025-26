package infrastructure.mapper.entity;

import domain.model.BookingModel;
import infrastructure.persistance.BookingEntity;
import org.mapstruct.Mapping;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookingMapper {
    BookingModel zaDomen(BookingEntity entity);

    @Mapping(target = "guest", ignore = true)
    @Mapping(target = "policy", ignore = true)
    BookingEntity zaEntitet(BookingModel booking);
}
