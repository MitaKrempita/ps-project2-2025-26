package infrastructure.repositories.spring;

import infrastructure.persistance.CancellationPolicyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringCancellationPolicyRepository extends JpaRepository<CancellationPolicyEntity,Integer> {

}
