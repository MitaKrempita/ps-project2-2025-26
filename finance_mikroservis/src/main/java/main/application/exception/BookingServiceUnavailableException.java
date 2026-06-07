package main.application.exception;

public class BookingServiceUnavailableException extends RuntimeException {

    public BookingServiceUnavailableException() {
        super();
    }

    public BookingServiceUnavailableException(String message) {
        super(message);
    }

    public BookingServiceUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }

    public BookingServiceUnavailableException(Throwable cause) {
    super(cause);
    }

}
