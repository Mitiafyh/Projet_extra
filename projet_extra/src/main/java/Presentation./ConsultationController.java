package Presentation;

import annotation.Controller;
import annotation.UrlMapping;
import Utils.ModelAndView;
import java.util.List;
import org.springframework.context.ApplicationContext;

import Model.Etablissement;
import Model.Medecin;
import Model.Medicament;
import Model.Patient;
import Service.ConsultationService;
import Service.PatientService;
import Service.MedecinService;
import Service.MedicamentService;
import Service.EtablissementService;

@Controller
public class ConsultationController {
    
    @UrlMapping(value = "/consultationForm", method = "GET")
    public  ModelAndView consultationForm(ApplicationContext springContext){
        ApplicationContext context = (ApplicationContext) springContext;
        
        ModelAndView mv = new ModelAndView("consultationForm");
        
        PatientService patientService = context.getBean(PatientService.class);
        MedecinService medecinService = context.getBean(MedecinService.class);
        MedicamentService medicamentService = context.getBean(MedicamentService.class);
        EtablissementService etablissementService = context.getBean(EtablissementService.class);

        List<Patient> patients = patientService.getAllPatient();
        List<Medecin> medecins = medecinService.getAllMedecin();
        List<Medicament> medicaments = medicamentService.getAllMedicament();
        List<Etablissement> etablissements = etablissementService.getAllEtablissement();
        
        mv.addItem("patients", patients);
        mv.addItem("medecins", medecins);
        mv.addItem("medicaments", medicaments);
        mv.addItem("etablissements", etablissements);

        return mv;

    }
}
