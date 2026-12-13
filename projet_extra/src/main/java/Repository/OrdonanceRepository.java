package Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import Model.Ordonance;

@Repository
public interface OrdonanceRepository extends JpaRepository<Ordonance, Integer> {
}