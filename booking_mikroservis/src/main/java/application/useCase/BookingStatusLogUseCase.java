package application.useCase;

import domain.model.BookingStatusLogModel;
import domain.repository.BookingStatusLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingStatusLogUseCase {
    private final BookingStatusLogRepository repository;
    public BookingStatusLogUseCase(BookingStatusLogRepository repository) {
        this.repository = repository;
    }

    public BookingStatusLogModel save(BookingStatusLogModel bookingStatusLogModel) {
        return repository.save(bookingStatusLogModel);
    }
    public BookingStatusLogModel update(BookingStatusLogModel bookingStatusLogModel) {
        return repository.update(bookingStatusLogModel);
    }
    public void delete(Integer id) {
        repository.delete(id);
    }
    public Optional<BookingStatusLogModel> findById(Integer id) {
        return repository.findById(id);
    }
    public List<BookingStatusLogModel> findAll() {
        return repository.findAll();
    }
    public void deleteAllByBookingId(Integer id)
    {
        repository.deleteAllByBookingId(id);
    }
}
