package infrastructure.persistance;

import jakarta.persistence.*;

import java.time.Instant;

@Table(name = "booking_status_logs")
@Entity
public class BookingStatusLogEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
    @Column(name = "booking_id") private Integer bookingId;
    @ManyToOne @JoinColumn(name="booking_id", insertable = false, updatable = false) private BookingEntity booking;
    @Column(name = "old_status") private String oldStatus;
    @Column(name = "new_status") private String newStatus;
    @Column(name = "changed_at") private Instant changedAt;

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

    public BookingEntity getBooking() {
        return booking;
    }

    public void setBooking(BookingEntity booking) {
        this.booking = booking;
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
