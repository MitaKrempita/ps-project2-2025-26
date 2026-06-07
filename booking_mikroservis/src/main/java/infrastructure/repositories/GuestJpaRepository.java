package infrastructure.repositories;

import domain.model.GuestModel;
import domain.repository.GuestRepository;
import infrastructure.mapper.entity.GuestMapper;
import infrastructure.repositories.spring.SpringGuestJpaRepository;
import infrastructure.persistance.GuestEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class GuestJpaRepository implements GuestRepository {
    private final SpringGuestJpaRepository springGuestJpaRepository;
    private final GuestMapper guestMapper;

    public GuestJpaRepository(SpringGuestJpaRepository springGuestJpaRepository, GuestMapper guestMapper) {
        this.springGuestJpaRepository = springGuestJpaRepository;
        this.guestMapper = guestMapper;
    }

    @Override
    public GuestModel getGuestByEmail(String email) {
        return springGuestJpaRepository.findByEmail(email)
                .map(guestMapper::zaDomen)
                .orElse(null);
    }

    @Override
    public GuestModel getGuestById(int id) {
        return springGuestJpaRepository.findById(id)
                .map(guestMapper::zaDomen)
                .orElse(null);
    }

    @Override
    public List<GuestModel> getAllGuests() {
        return springGuestJpaRepository.findAll()
                .stream()
                .map(guestMapper::zaDomen)
                .toList();
    }

    @Override
    public GuestModel saveGuest(GuestModel guest) {
        GuestEntity entity = guestMapper.zaEntitet(guest);
        GuestEntity saved = springGuestJpaRepository.save(entity);
        return guestMapper.zaDomen(saved);
    }

    @Override
    public GuestModel updateGuest(GuestModel guest) {
        GuestEntity saved = springGuestJpaRepository.save(guestMapper.zaEntitet(guest));
        return guestMapper.zaDomen(saved);
    }

    @Override
    public void deleteGuest(int id) {
        springGuestJpaRepository.deleteById(id);
    }

    @Override
    public GuestModel getGuestByTelefon(String telefon) {
        return springGuestJpaRepository.findByTelefon(telefon)
                .map(guestMapper::zaDomen)
                .orElse(null);
    }
}
