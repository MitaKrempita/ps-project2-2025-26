package domain.repository;

import domain.model.BookingStatusLogModel;

import java.util.List;
import java.util.Optional;

public interface BookingStatusLogRepository {

    BookingStatusLogModel save(BookingStatusLogModel bookingStatusLogModel);
    BookingStatusLogModel update(BookingStatusLogModel bookingStatusLogModel);
    void delete(Integer id);
    Optional<BookingStatusLogModel> findById(Integer id);
    List<BookingStatusLogModel> findAll();
    void deleteAllByBookingId(Integer id);
}
