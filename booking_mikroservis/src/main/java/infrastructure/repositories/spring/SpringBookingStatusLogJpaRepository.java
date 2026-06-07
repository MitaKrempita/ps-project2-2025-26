package infrastructure.repositories.spring;

import infrastructure.persistance.BookingStatusLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringBookingStatusLogJpaRepository extends JpaRepository<BookingStatusLogEntity,Integer> {

    void deleteAllByBookingId(Integer bookingId);
}
