package infrastructure.repositories;

import domain.model.BookingStatusLogModel;
import domain.repository.BookingStatusLogRepository;
import infrastructure.mapper.entity.BookingStatusLogMapper;
import infrastructure.repositories.spring.SpringBookingStatusLogJpaRepository;
import infrastructure.persistance.BookingStatusLogEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public class BookingStatusLogJpaRepository implements BookingStatusLogRepository {

    private final SpringBookingStatusLogJpaRepository repository;
    private final BookingStatusLogMapper mapper;

    public BookingStatusLogJpaRepository(SpringBookingStatusLogJpaRepository repository, BookingStatusLogMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public BookingStatusLogModel save(BookingStatusLogModel bookingStatusLogModel) {
        BookingStatusLogEntity entitet = mapper.zaEntity(bookingStatusLogModel);
        entitet = repository.save(entitet);
        return mapper.zaModel(entitet);
    }

    @Override
    public BookingStatusLogModel update(BookingStatusLogModel bookingStatusLogModel) {
        BookingStatusLogEntity entitet = mapper.zaEntity(bookingStatusLogModel);
        entitet = repository.save(entitet);
        return mapper.zaModel(entitet);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<BookingStatusLogModel> findById(Integer id) {
        return repository.findById(id).map(mapper::zaModel);
    }

    @Override
    public List<BookingStatusLogModel> findAll() {
        return repository.findAll().stream().map(mapper::zaModel).toList();
    }

    @Override
    public void deleteAllByBookingId(Integer id) {
        repository.deleteAllByBookingId(id);
    }
}
