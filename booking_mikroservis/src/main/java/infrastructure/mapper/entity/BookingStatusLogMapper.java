package infrastructure.mapper.entity;

import domain.model.BookingStatusLogModel;
import infrastructure.persistance.BookingStatusLogEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookingStatusLogMapper {
    BookingStatusLogModel zaModel(BookingStatusLogEntity bookingStatusLogEntity);
    BookingStatusLogEntity zaEntity(BookingStatusLogModel bookingStatusLogModel);
}
