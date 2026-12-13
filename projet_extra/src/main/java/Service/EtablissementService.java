package Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Model.Etablissement;
import Repository.EtablissementRepository;

@Service
public class EtablissementService {

    @Autowired
    private EtablissementRepository etablissementRepository;

    public List<Etablissement> getAllEtablissement() {
        return etablissementRepository.findAll();
    }

    public Etablissement findById(int id) {
        return etablissementRepository.findById(id).orElse(null);
    }

    public Etablissement save(Etablissement etablissement) {
        return etablissementRepository.save(etablissement);
    }
}