package infrastructure.mapper.entity;

import domain.model.BookingFinancialSummaryModel;
import infrastructure.projection.BookingFinancialSummaryProjection;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookingFinancialSummaryMapper {
    BookingFinancialSummaryModel zaDomen(BookingFinancialSummaryProjection projection);
}
