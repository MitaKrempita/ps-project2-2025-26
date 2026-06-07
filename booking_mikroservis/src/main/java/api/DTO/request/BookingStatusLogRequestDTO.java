package api.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public class BookingStatusLogRequestDTO {
    @Schema(example = "1") private Integer id;

    @NotNull @Schema(example = "1",description = "id za booking") private Integer bookingId;

    @NotNull @Schema(example = "PENDING",description = "status pre promene za booking") private String oldStatus;

    @NotNull @Schema(example = "CONFIRMED",description = "status posle promene za booking") private String newStatus;

    @NotNull @Schema(example = "2024-01-01T12:00:00Z",description = "kada se desila promena") private Instant changedAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getBookingId() {
        return bookingId;
    }

    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }

    public String getOldStatus() {
        return oldStatus;
    }

    public void setOldStatus(String oldStatus) {
        this.oldStatus = oldStatus;
    }

    public String getNewStatus() {
        return newStatus;
    }

    public void setNewStatus(String newStatus) {
        this.newStatus = newStatus;
    }

    public Instant getChangedAt() {
        return changedAt;
    }

    public void setChangedAt(Instant changedAt) {
        this.changedAt = changedAt;
    }
}
