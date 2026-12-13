package Repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import Model.Medecin;

public interface MedecinRepository extends JpaRepository<Medecin, Integer>{
   

}
