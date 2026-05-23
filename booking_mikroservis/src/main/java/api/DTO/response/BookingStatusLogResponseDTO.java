package api.DTO.response;

import java.time.Instant;

public class BookingStatusLogResponseDTO {

    private final int id;
    private final Integer bookingId;
    private final String oldStatus;
    private final String newStatus;
    private final Instant changedAt;

    public BookingStatusLogResponseDTO(int id, Integer bookingId, String oldStatus, String newStatus, Instant changedAt) {
        this.id = id;
        this.bookingId = bookingId;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.changedAt = changedAt;
    }

    public int getId() {
        return id;
    }

    public Integer getBookingId() {
        return bookingId;
    }

    public String getOldStatus() {
        return oldStatus;
    }

    public String getNewStatus() {
        return newStatus;
    }

    public Instant getChangedAt() {
        return changedAt;
    }
}
