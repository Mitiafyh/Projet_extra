package Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Model.Parametre;
import Repository.ParametreRepository;

@Service
public class ParametreService {

    @Autowired
    private ParametreRepository parametreRepository;

    public List<Parametre> findAll() {
        return parametreRepository.findAll();
    }

    public Parametre findById(int id) {
        return parametreRepository.findById(id).orElse(null);
    }

    public Parametre save(Parametre parametre) {
        return parametreRepository.save(parametre);
    }
}