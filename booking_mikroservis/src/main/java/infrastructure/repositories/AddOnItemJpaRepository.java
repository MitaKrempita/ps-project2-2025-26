package infrastructure.repositories;

import domain.model.AddOnItemModel;
import domain.repository.AddOnItemRepository;
import infrastructure.mapper.entity.AddOnItemMapper;
import infrastructure.repositories.spring.SpringAddOnItemJpaRepository;
import infrastructure.persistance.AddOnItemEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AddOnItemJpaRepository implements AddOnItemRepository {
    private final SpringAddOnItemJpaRepository repository;
    private final AddOnItemMapper mapper;

    public AddOnItemJpaRepository(SpringAddOnItemJpaRepository repository, AddOnItemMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public AddOnItemModel save(AddOnItemModel model) {
        AddOnItemEntity entity = mapper.zaEntity(model);
        return mapper.zaModel(repository.save(entity));
    }

    @Override
    public Optional<AddOnItemModel> findById(Integer id) {
        return repository.findById(id).map(mapper::zaModel);
    }

    @Override
    public List<AddOnItemModel> findAllByBookingId(Integer id) {
        return repository.findAllByBookingId(id).stream().map(mapper::zaModel).toList();
    }

    @Override
    public void deleteById(Integer id) {
         repository.deleteById(id);
    }

    @Override
    public void deleteAllByBookingId(Integer id) {
        repository.deleteAllByBookingId(id);
    }
}
