package infrastructure.repositories;

import domain.model.CancellationPolicyModel;
import domain.repository.CancellationPolicyRepository;
import infrastructure.mapper.entity.CancellationPolicyMapper;
import infrastructure.repositories.spring.SpringCancellationPolicyRepository;
import infrastructure.persistance.CancellationPolicyEntity;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class CancellationPolicyJpaRepository implements CancellationPolicyRepository {

    private final SpringCancellationPolicyRepository cancellationPolicyRepository;
    private final CancellationPolicyMapper cancellationPolicyMapper;

    public CancellationPolicyJpaRepository(SpringCancellationPolicyRepository cancellationPolicyRepository, CancellationPolicyMapper cancellationPolicyMapper) {
        this.cancellationPolicyRepository = cancellationPolicyRepository;
        this.cancellationPolicyMapper = cancellationPolicyMapper;
    }

    @Override
    public CancellationPolicyModel save(CancellationPolicyModel cancellationPolicyModel) {
        CancellationPolicyEntity cancellationPolicyEntity = cancellationPolicyMapper.zaEntity(cancellationPolicyModel);
        cancellationPolicyEntity =  cancellationPolicyRepository.save(cancellationPolicyEntity);
        return cancellationPolicyMapper.zaDomen(cancellationPolicyEntity);
    }

    @Override
    public CancellationPolicyModel update(CancellationPolicyModel cancellationPolicyModel) {
        CancellationPolicyEntity entity = cancellationPolicyMapper.zaEntity(cancellationPolicyModel);
        entity = cancellationPolicyRepository.save(entity);
        return cancellationPolicyMapper.zaDomen(entity);
    }

    @Override
    public void delete(Integer id) {
        cancellationPolicyRepository.deleteById(id);
    }

    @Override
    public Optional<CancellationPolicyModel> findById(Integer id) {
        return cancellationPolicyRepository.findById(id).map(cancellationPolicyMapper::zaDomen);
    }
}
