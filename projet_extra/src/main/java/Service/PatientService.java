package Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Model.Patient;
import Repository.PatientRepository;

@Service
public class PatientService{
    
    private static final String CDN_PATIENT_BASE = "/usr/local/cdn/patient";
    @Autowired 
    private PatientRepository patientRepository;

    public List<Patient> getAllPatient(){
        return patientRepository.findAll();
    }
    public int save(Patient p){
        patientRepository.save(p);
        return p.getId();
    }
    public void deletePatient(int id){
        patientRepository.deleteById(id);
        supprimerQrCodePatient(id);
    }
    public Patient getPatientById(int id){
        return patientRepository.findById(id).orElse(null);
    }

    public int update(Patient p){
        patientRepository.save(p);
        return p.getId();
    }
    private void supprimerQrCodePatient(int id) {
        Path patientDir = Paths.get(CDN_PATIENT_BASE, String.valueOf(id));
        if (!Files.exists(patientDir)) {
            return;
        }

        try (Stream<Path> walk = Files.walk(patientDir)) {
            walk.sorted(Comparator.reverseOrder())
                .forEach(path -> {
                    try {
                        Files.deleteIfExists(path);
                    } catch (IOException e) {
                        System.err.println("Impossible de supprimer " + path + " : " + e.getMessage());
                    }
                });
        } catch (IOException e) {
            System.err.println("Erreur lors du nettoyage du QR code pour le patient " + id + " : " + e.getMessage());
        }
    }
    
}