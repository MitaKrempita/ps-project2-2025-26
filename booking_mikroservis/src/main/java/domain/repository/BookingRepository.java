package domain.repository;

import domain.model.AddOnItemModel;
import domain.model.BookingFinancialSummaryModel;
import domain.model.BookingModel;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface BookingRepository {

    BookingModel save(BookingModel booking);
    Optional<BookingModel> findById(Integer id);
    List<BookingModel> findAll();
    List<BookingModel> findAllByGuestId(Integer guestId);
    BookingModel update(BookingModel booking);
    void delete(BookingModel booking);
    List<BookingModel> findAllBookingsBetweenDates(Date start, Date end);
    boolean confirmBooking(Integer bookingId);
    boolean cancelBooking(Integer bookingId);
    List<AddOnItemModel> addOnItemsByBookingId(Integer bookingId);
    Optional<BookingFinancialSummaryModel> findFinancialSummaryByBookingId(Integer bookingId);

}
