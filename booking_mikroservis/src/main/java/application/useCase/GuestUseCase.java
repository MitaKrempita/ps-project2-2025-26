package application.useCase;

import domain.model.GuestModel;
import domain.repository.GuestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GuestUseCase {
    private final GuestRepository guestRepository;

    public GuestUseCase(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    public GuestModel getGuestByEmail(String email){
        return guestRepository.getGuestByEmail(email);
    }
    public GuestModel getGuestById(Integer id){
        return guestRepository.getGuestById(id);
    }
    public List<GuestModel> getAllGuests(){
        return guestRepository.getAllGuests();
    }
    public GuestModel saveGuest(GuestModel guest){
        return guestRepository.saveGuest(guest);
    }
    public GuestModel updateGuest(GuestModel guest){
        return guestRepository.updateGuest(guest);
    }
    public void deleteGuestById(Integer id){
        guestRepository.deleteGuest(id);
    }
    public GuestModel getGuestByTelefon(String telefon){
        return guestRepository.getGuestByTelefon(telefon);
    }
}
