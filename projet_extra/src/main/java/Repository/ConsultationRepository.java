package Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import Model.Consultation;

@Repository
public interface ConsultationRepository extends JpaRepository<Consultation, Integer> {
}