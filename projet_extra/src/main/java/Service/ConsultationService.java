package Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import Model.Consultation;
import Model.Medicament;
import Model.Ordonance;
import Model.OrdonanceFille;
import Model.Parametre;
import Repository.ConsultationRepository;
import Repository.MedicamentRepository;
import Repository.OrdonanceFilleRepository;
import Repository.OrdonanceRepository;
import Repository.ParametreRepository;

@Service
public class ConsultationService {

    @Autowired
    private ConsultationRepository consultationRepository;

    @Autowired
    private MedicamentRepository medicamentRepository;

    @Autowired
    private OrdonanceRepository ordonanceRepository;

    @Autowired
    private OrdonanceFilleRepository ordonanceFilleRepository;

    @Autowired
    private ParametreRepository parametreRepository;

    @Transactional(rollbackFor = Exception.class)
    public Consultation save(Consultation consultation, Parametre parametre, List<OrdonanceFille> ordonanceFilles) {
        consultation.setOrdonance(null);
        consultation.setParametre(null);
        Consultation savedConsultation = consultationRepository.saveAndFlush(consultation);

        if (parametre != null) {
            parametre.setConsultation(savedConsultation);
            parametreRepository.save(parametre);
            savedConsultation.setParametre(parametre);
        }

        if (ordonanceFilles != null && !ordonanceFilles.isEmpty()) {
            Ordonance ordonance = null;

            for (OrdonanceFille ligneInput : ordonanceFilles) {
                if (ligneInput == null || ligneInput.getMedicament() == null
                        || ligneInput.getMedicament().getId() == 0) {
                    continue;
                }

                int idMed = ligneInput.getMedicament().getId();
                Medicament medManaged = medicamentRepository.findById(idMed)
                        .orElseThrow(() -> new IllegalArgumentException("Médicament introuvable : id=" + idMed));

                if (ordonance == null) {
                    ordonance = new Ordonance();
                    ordonance.setConsultation(savedConsultation);
                    ordonance = ordonanceRepository.save(ordonance);
                    savedConsultation.setOrdonance(ordonance);
                }

                OrdonanceFille ligne = new OrdonanceFille();
                ligne.setOrdonance(ordonance);
                ligne.setMedicament(medManaged);
                ligne.setMatin(ligneInput.getMatin());
                ligne.setMidi(ligneInput.getMidi());
                ligne.setSoir(ligneInput.getSoir());
                ligne.setDuree(ligneInput.getDuree());

                ordonanceFilleRepository.save(ligne);
            }
        }

        return savedConsultation;
    }
    public List<Consultation> getConsultationsByPatient(int patientId) {
    return consultationRepository.findByPatient_IdOrderByDatyDesc(patientId);
}
}
