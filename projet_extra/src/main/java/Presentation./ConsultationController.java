package Presentation;

import annotation.Controller;
import annotation.UrlMapping;
import Utils.ModelAndView;
import java.util.List;
import org.springframework.context.ApplicationContext;

import Model.Consultation;
import Model.Etablissement;
import Model.Medecin;
import Model.Medicament;
import Model.OrdonanceFille;
import Model.Parametre;
import Model.Patient;
import Service.ConsultationService;
import Service.PatientService;
import Service.MedecinService;
import Service.MedicamentService;
import Service.EtablissementService;
import annotation.WebAPI;

@Controller
public class ConsultationController {

    @UrlMapping(value = "/consultationForm", method = "GET")
    public ModelAndView consultationForm(ApplicationContext springContext) {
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

    @UrlMapping(value = "/consultationRegister", method = "POST")
    public ModelAndView registerConsultation(
            ApplicationContext springContext,
            Consultation consultation,
            Parametre parametre,
            List<OrdonanceFille> ordonanceFille) {

        ModelAndView mv = new ModelAndView("consultationForm");

        try {
            ConsultationService consultationService = springContext.getBean(ConsultationService.class);
            Consultation c = consultationService.save(consultation, parametre, ordonanceFille);

            if (c != null && c.getId() > 0) {
                mv.addItem("message", "Consultation enregistrée avec succès");
            } else {
                mv.addItem("erreur", "Erreur lors de l'enregistrement de la consultation");
            }
        } catch (Exception e) {
            mv.addItem("erreur", "Erreur lors de l'enregistrement : " + e.getMessage());
        }

        mv.addItem("patients", springContext.getBean(PatientService.class).getAllPatient());
        mv.addItem("medecins", springContext.getBean(MedecinService.class).getAllMedecin());
        mv.addItem("medicaments", springContext.getBean(MedicamentService.class).getAllMedicament());
        mv.addItem("etablissements", springContext.getBean(EtablissementService.class).getAllEtablissement());

        return mv;
    }

    @WebAPI
    @UrlMapping(value = "/consultationPatient", method = "GET")
    public List<Consultation> getConsultationsByPatient(ApplicationContext springContext, int patientId) {
        ConsultationService consultationService = springContext.getBean(ConsultationService.class);
        return consultationService.getConsultationsByPatient(patientId);
    }

}
