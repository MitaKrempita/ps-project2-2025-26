package infrastructure.persistance;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Table(name = "guests")
@Entity
@Getter
@Setter
public class GuestEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "first_name") private String firstName;
    @Column(name = "last_name")private String lastName;
    @Column(unique = true) private String email;
    @Column(unique = true) private String telefon;

    @JsonIgnore
    @OneToMany(mappedBy = "guest", cascade = CascadeType.REMOVE)
    private List<BookingEntity> bookings;
}
