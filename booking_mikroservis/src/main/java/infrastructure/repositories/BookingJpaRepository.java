package infrastructure.repositories;

import domain.model.AddOnItemModel;
import domain.model.BookingFinancialSummaryModel;
import domain.model.BookingModel;
import domain.repository.BookingRepository;
import infrastructure.mapper.entity.AddOnItemMapper;
import infrastructure.mapper.entity.BookingFinancialSummaryMapper;
import infrastructure.mapper.entity.BookingMapper;
import infrastructure.repositories.spring.SpringBookingJpaRepository;
import infrastructure.persistance.BookingEntity;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public class BookingJpaRepository implements BookingRepository {

    private final BookingMapper bookingmaper;
    private final SpringBookingJpaRepository springJpaRepository;
    private final AddOnItemMapper addOnItemMapper;
    private final BookingFinancialSummaryMapper bookingFinancialSummaryMapper;

    public BookingJpaRepository(BookingMapper bookingmaper,
                                SpringBookingJpaRepository springbookingrepository, AddOnItemMapper addOnItemMapper,
                                BookingFinancialSummaryMapper bookingFinancialSummaryMapper) {
        this.bookingmaper = bookingmaper;
        this.springJpaRepository = springbookingrepository;
        this.addOnItemMapper = addOnItemMapper;
        this.bookingFinancialSummaryMapper = bookingFinancialSummaryMapper;
    }
    @Override
    public BookingModel save(BookingModel booking) {
        BookingEntity entity = bookingmaper.zaEntitet(booking);
        entity = springJpaRepository.save(entity);
        return bookingmaper.zaDomen(entity);
    }

    @Override
    public Optional<BookingModel> findById(Integer id) {
        return springJpaRepository.findById(id).map(bookingmaper::zaDomen);
    }

    @Override
    public List<BookingModel> findAll() {
        return springJpaRepository.findAll()
                .stream()
                .map(bookingmaper::zaDomen)
                .toList();
    }

    @Override
    public List<BookingModel> findAllByGuestId(Integer guest_id) {
        return springJpaRepository.findAllByGuest_Id(guest_id)
                .stream()
                .map(bookingmaper::zaDomen)
                .toList();
    }

    @Override
    public BookingModel update(BookingModel booking) {
        BookingEntity entity = bookingmaper.zaEntitet(booking);
        entity = springJpaRepository.save(entity);
        return bookingmaper.zaDomen(entity);
    }

    @Override
    public void delete(BookingModel booking) {
        springJpaRepository.delete(bookingmaper.zaEntitet(booking));
    }

    @Override
    public List<BookingModel> findAllBookingsBetweenDates(Date start, Date end) {
        return springJpaRepository.findAllBookingsBetweenDates(start, end).stream().map(bookingmaper::zaDomen).toList();
    }

    @Override
    public boolean confirmBooking(Integer bookingId) {
        return springJpaRepository.confirmBookingById(bookingId)>0;
    }

    @Override
    public boolean cancelBooking(Integer bookingId) {
       return springJpaRepository.cancelBookingById(bookingId) > 0;
    }

    @Override
    public List<AddOnItemModel> addOnItemsByBookingId(Integer bookingId) {
        return springJpaRepository.addOnItemsByBookingId(bookingId).stream().map(addOnItemMapper::zaModel).toList();
    }

    @Override
    public Optional<BookingFinancialSummaryModel> findFinancialSummaryByBookingId(Integer bookingId) {
        return Optional.ofNullable(springJpaRepository.findFinancialSummaryByBookingId(bookingId))
                .map(bookingFinancialSummaryMapper::zaDomen);
    }


}
