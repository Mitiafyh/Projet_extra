package Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Model.Medecin;
import Repository.MedecinRepository;

@Service
public class MedecinService {

    @Autowired
    private MedecinRepository medecinRepository;

    public List<Medecin> getAllMedecin() {
        return medecinRepository.findAll();
    }

    public Medecin findById(int id) {
        return medecinRepository.findById(id).orElse(null);
    }

    public Medecin save(Medecin medecin) {
        return medecinRepository.save(medecin);
    }
}