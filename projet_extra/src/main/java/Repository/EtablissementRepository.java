package Repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import Model.Etablissement;

public interface EtablissementRepository extends JpaRepository<Etablissement, Integer>{
   

}
