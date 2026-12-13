package Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Model.OrdonanceFille;
import Repository.OrdonanceFilleRepository;

@Service
public class OrdonanceFilleService {

    @Autowired
    private OrdonanceFilleRepository ordonanceFilleRepository;

    public List<OrdonanceFille> getAllOrdonanceFille() {
        return ordonanceFilleRepository.findAll();
    }

    public OrdonanceFille findById(int id) {
        return ordonanceFilleRepository.findById(id).orElse(null);
    }

    public OrdonanceFille save(OrdonanceFille ordonanceFille) {
        return ordonanceFilleRepository.save(ordonanceFille);
    }
}