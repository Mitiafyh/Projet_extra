package Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Model.Ordonance;
import Repository.OrdonanceRepository;

@Service
public class OrdonanceService {

    @Autowired
    private OrdonanceRepository ordonanceRepository;

    public List<Ordonance> findAll() {
        return ordonanceRepository.findAll();
    }

    public Ordonance findById(int id) {
        return ordonanceRepository.findById(id).orElse(null);
    }

    public Ordonance save(Ordonance ordonance) {
        return ordonanceRepository.save(ordonance);
    }
}