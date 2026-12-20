package Repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import Model.Parametre;

@Repository
public interface ParametreRepository extends JpaRepository<Parametre, Integer> {
}