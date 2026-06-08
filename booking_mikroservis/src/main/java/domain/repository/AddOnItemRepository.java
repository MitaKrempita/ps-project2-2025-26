package domain.repository;

import domain.model.AddOnItemModel;

import java.util.List;
import java.util.Optional;

public interface AddOnItemRepository {
    AddOnItemModel save(AddOnItemModel addOnItemModel);
    Optional<AddOnItemModel> findById(Integer id);
    List<AddOnItemModel> findAllByBookingId(Integer id);
    void deleteById(Integer id);
    void deleteAllByBookingId(Integer id);
}
