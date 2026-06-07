package main.application.client.service;

import feign.FeignException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import main.application.client.BookingClient;
import main.application.client.dto.BookingDTO;
import main.application.client.dto.BookingFinancialSummaryDTO;
import main.application.exception.BookingServiceUnavailableException;

@Service
public class BookingClientService {
    private final BookingClient bookingClient;
    private final static Logger logger = LoggerFactory.getLogger(BookingClientService.class);

    public BookingClientService(BookingClient bookingClient) {
        this.bookingClient = bookingClient;
    }

    @CircuitBreaker(name = "bookingService", fallbackMethod = "fallbackFindBookingById")
    public BookingDTO findBookingById(Integer id) {
        try {
            return bookingClient.findBookingById(id);
        } catch (FeignException e) {
            if (e.status() > 0 && e.status() < 500) {
                throw new ResponseStatusException(HttpStatus.valueOf(e.status()), "Booking request failed");
            }
            throw e;
        }
    }

    public BookingDTO fallbackFindBookingById(Integer id, Throwable throwable) {
        logger.error("Error occurred while fetching booking by ID: {}", id, throwable);
        if (throwable instanceof ResponseStatusException responseStatusException) {
            throw responseStatusException;
        }
        FeignException feignException = extractFeignException(throwable);
        if (feignException != null && feignException.status() > 0 && feignException.status() < 500) {
            throw new ResponseStatusException(HttpStatus.valueOf(feignException.status()), "Booking request failed");
        }
        throw new BookingServiceUnavailableException("Booking service is currently unavailable. Please try again later.");
    }


    @CircuitBreaker(name = "bookingService", fallbackMethod = "fallbackTotalPrice")
    public Double totalPrice(Integer id) {
        try {
            return bookingClient.totalPrice(id);
        } catch (FeignException e) {
            if (e.status() > 0 && e.status() < 500) {
                throw new ResponseStatusException(HttpStatus.valueOf(e.status()), "Booking request failed");
            }
            throw e;
        }
    }

    public Double fallbackTotalPrice(Integer id, Throwable throwable) {
        logger.error("Error occurred while fetching total price for booking ID: {}", id, throwable);
        if (throwable instanceof ResponseStatusException responseStatusException) {
            throw responseStatusException;
        }
        FeignException feignException = extractFeignException(throwable);
        if (feignException != null && feignException.status() > 0 && feignException.status() < 500) {
            throw new ResponseStatusException(HttpStatus.valueOf(feignException.status()), "Booking request failed");
        }
        throw new BookingServiceUnavailableException("Booking service is currently unavailable. Please try again later.");
    }

    @CircuitBreaker(name = "bookingService", fallbackMethod = "fallbackFindFinancialSummaryById")
    public BookingFinancialSummaryDTO findFinancialSummaryById(Integer id) {
        try {
            return bookingClient.findFinancialSummaryById(id);
        } catch (FeignException e) {
            if (e.status() > 0 && e.status() < 500) {
                throw new ResponseStatusException(HttpStatus.valueOf(e.status()), "Booking request failed");
            }
            throw e;
        }
    }

    public BookingFinancialSummaryDTO fallbackFindFinancialSummaryById(Integer id, Throwable throwable) {
        logger.error("Error occurred while fetching financial summary for booking ID: {}", id, throwable);
        if (throwable instanceof ResponseStatusException responseStatusException) {
            throw responseStatusException;
        }
        FeignException feignException = extractFeignException(throwable);
        if (feignException != null && feignException.status() > 0 && feignException.status() < 500) {
            throw new ResponseStatusException(HttpStatus.valueOf(feignException.status()), "Booking request failed");
        }
        throw new BookingServiceUnavailableException("Booking service is currently unavailable. Please try again later.");
    }

    private FeignException extractFeignException(Throwable throwable) {
        if (throwable instanceof FeignException feignException) {
            return feignException;
        }
        if (throwable != null && throwable.getCause() instanceof FeignException feignException) {
            return feignException;
        }
        return null;
    }
}
