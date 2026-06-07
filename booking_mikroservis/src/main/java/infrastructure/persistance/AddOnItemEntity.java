package infrastructure.persistance;

import jakarta.persistence.*;

@Table(name = "add_on_items")
@Entity
public class AddOnItemEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private int id;

    @Column(name = "booking_id") private Integer bookingId;
    @ManyToOne @JoinColumn(name="booking_id", insertable = false, updatable = false) private BookingEntity booking;
    @Column(name = "service_name")private String serviceName;
    private double price;

    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
