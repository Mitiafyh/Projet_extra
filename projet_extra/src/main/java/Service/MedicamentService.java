package Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Model.Medicament;
import Repository.MedicamentRepository;

@Service
public class MedicamentService {

    @Autowired
    private MedicamentRepository medicamentRepository;

    public List<Medicament> getAllMedicament() {
        return medicamentRepository.findAll();
    }

    public Medicament findById(int id) {
        return medicamentRepository.findById(id).orElse(null);
    }

    public Medicament save(Medicament medicament) {
        return medicamentRepository.save(medicament);
    }
}