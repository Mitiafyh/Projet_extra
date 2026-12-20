package Repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import Model.Medicament;

public interface MedicamentRepository extends JpaRepository<Medicament, Integer>{
   

}
