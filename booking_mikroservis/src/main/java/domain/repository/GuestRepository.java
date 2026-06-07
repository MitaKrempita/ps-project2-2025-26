package domain.repository;

import domain.model.GuestModel;

import java.util.List;

public interface GuestRepository {
    GuestModel getGuestByEmail(String email);
    GuestModel getGuestById(int id);
    List<GuestModel> getAllGuests();
    GuestModel saveGuest(GuestModel guest);
    GuestModel updateGuest(GuestModel guest);
    void deleteGuest(int id);
    GuestModel getGuestByTelefon(String telefon);
}
