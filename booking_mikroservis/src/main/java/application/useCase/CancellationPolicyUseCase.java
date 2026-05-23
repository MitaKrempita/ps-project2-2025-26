package application.useCase;

import domain.model.CancellationPolicyModel;
import domain.repository.CancellationPolicyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class CancellationPolicyUseCase {
    private final CancellationPolicyRepository cancellationPolicyRepository;

    public CancellationPolicyUseCase(CancellationPolicyRepository cancellationPolicyRepository) {
        this.cancellationPolicyRepository = cancellationPolicyRepository;
    }
    public CancellationPolicyModel save(CancellationPolicyModel cancellationPolicyModel) {
        return cancellationPolicyRepository.save(cancellationPolicyModel);
    }
    public CancellationPolicyModel update(CancellationPolicyModel cancellationPolicyModel) {
    return cancellationPolicyRepository.update(cancellationPolicyModel);
    }
    @Transactional
    public void delete(Integer id) {
        cancellationPolicyRepository.delete(id);
    }
    public Optional<CancellationPolicyModel> findById(Integer id) {
        return cancellationPolicyRepository.findById(id);
    }
}
