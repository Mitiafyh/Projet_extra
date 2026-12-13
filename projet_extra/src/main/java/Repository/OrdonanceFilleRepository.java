package Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import Model.OrdonanceFille;

@Repository
public interface OrdonanceFilleRepository extends JpaRepository<OrdonanceFille, Integer> {
}