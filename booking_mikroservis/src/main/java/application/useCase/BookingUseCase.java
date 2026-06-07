package application.useCase;

import application.client.AccomodationClient;
import application.messaging.publisher.BookingEventPublisher;
import domain.model.BookingFinancialSummaryModel;
import domain.model.BookingModel;
import domain.repository.BookingRepository;
import feign.FeignException;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.context.annotation.Lazy;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@RefreshScope
public class BookingUseCase {
    private final BookingRepository bookingRepository;
    private final AddOnItemUseCase addOnItemUseCase;
    private final BookingStatusLogUseCase bookingStatusLogUseCase;
    private final AccomodationClient accomodationClient;
    private final BookingEventPublisher bookingEventPublisher;

    public BookingUseCase(BookingRepository bookingRepository,
                          AddOnItemUseCase addOnItemUseCase,
                          BookingStatusLogUseCase bookingStatusLogUseCase,
                          @Lazy AccomodationClient accomodationClient,
                          BookingEventPublisher bookingEventPublisher) {
        this.bookingRepository = bookingRepository;
        this.addOnItemUseCase = addOnItemUseCase;
        this.bookingStatusLogUseCase = bookingStatusLogUseCase;
        this.accomodationClient = accomodationClient;
        this.bookingEventPublisher = bookingEventPublisher;
    }

    public Optional<BookingModel> findBookingById(Integer id) {
       return bookingRepository.findById(id);
    }
    public List<BookingModel> findAllBookings() {
        return bookingRepository.findAll();
    }
    public List<BookingModel> findAllBookingsByGuestId(Integer id) {
        return bookingRepository.findAllByGuestId(id);
    }
    @Transactional
    public BookingModel createBooking(BookingModel bookingModel) {
        try {
            accomodationClient.getUnitById((long) bookingModel.getUnitId());

            LocalDate start = bookingModel.getStartDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate end = bookingModel.getEndDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

            Boolean available = accomodationClient.checkAvailability((long) bookingModel.getUnitId(), start, end);
            if (available == null || !available) {
                throw new IllegalArgumentException("Accomodation unit is not available for selected dates");
            }
        } catch (FeignException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Accomodation unit does not exist: " + bookingModel.getUnitId());
        } catch (FeignException e) {
            if (e.status() >= 500 || e.status() == -1) {
                throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                        "Accomodation service is unavailable");
            }
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Error while validating accomodation data");
        }

        BookingModel saved = bookingRepository.save(bookingModel);
        bookingEventPublisher.publishCreated(saved, financialSummary(saved.getId()).orElse(null));
        return saved;
    }

    public BookingModel updateBooking(BookingModel bookingModel) {
        BookingModel updated = bookingRepository.update(bookingModel);
        bookingEventPublisher.publishUpdated(updated, financialSummary(updated.getId()).orElse(null));
        return updated;
    }
    @Transactional
    public void deleteBooking(BookingModel bookingModel) {
        Integer id = bookingModel.getId();
        Double finalTotal = totalPrice(id);
        addOnItemUseCase.deleteAllByBookingId(id);
        bookingStatusLogUseCase.deleteAllByBookingId(id);
        bookingRepository.delete(bookingModel);
        bookingEventPublisher.publishDeleted(bookingModel, finalTotal);
    }
    public List<BookingModel> findAllBookingBetweenDates(Date start, Date end) {
       return bookingRepository.findAllBookingsBetweenDates(start , end);
    }
    public Double totalPrice(Integer id)
    {
        double broj = bookingRepository.findById(id).map(BookingModel::getTotalPrice).orElse(0.0);
             broj += bookingRepository.addOnItemsByBookingId(id).stream().mapToDouble(addOnItem -> addOnItem.getPrice()).sum();
             return broj;
    }
    public void cancelBooking(Integer bookingId) {
        if (bookingRepository.cancelBooking(bookingId)) {
            bookingRepository.findById(bookingId)
                    .ifPresent(booking -> bookingEventPublisher.publishUpdated(booking, financialSummary(bookingId).orElse(null)));
        }
    }
    public void confirmBooking(Integer bookingId) {
        if (bookingRepository.confirmBooking(bookingId)) {
            bookingRepository.findById(bookingId)
                    .ifPresent(booking -> bookingEventPublisher.publishUpdated(booking, financialSummary(bookingId).orElse(null)));
        }
    }
    public Optional<BookingFinancialSummaryModel> findFinancialSummaryByBookingId(Integer id) {
        return bookingRepository.findFinancialSummaryByBookingId(id);
    }

    private Optional<BookingFinancialSummaryModel> financialSummary(Integer id) {
        if (id == null) {
            return Optional.empty();
        }
        return bookingRepository.findFinancialSummaryByBookingId(id);
    }
}
