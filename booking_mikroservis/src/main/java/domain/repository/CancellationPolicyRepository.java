package domain.repository;

import domain.model.CancellationPolicyModel;

import java.util.Optional;

public interface CancellationPolicyRepository {
    CancellationPolicyModel save(CancellationPolicyModel cancellationPolicyModel);
    CancellationPolicyModel update(CancellationPolicyModel cancellationPolicyModel);
    void delete(Integer id);
    Optional<CancellationPolicyModel> findById(Integer id);
}
