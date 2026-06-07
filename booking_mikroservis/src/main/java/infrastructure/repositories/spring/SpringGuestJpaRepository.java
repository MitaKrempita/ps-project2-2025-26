package infrastructure.repositories.spring;

import infrastructure.persistance.GuestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringGuestJpaRepository extends JpaRepository<GuestEntity,Integer> {

    Optional<GuestEntity> findByEmail(String email);
    Optional<GuestEntity> findByTelefon(String telefon);
}
