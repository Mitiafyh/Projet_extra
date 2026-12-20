package Model;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
@Table(name = "consultation")
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne
    @JoinColumn(name = "idMedecin")
    private Medecin medecin;

    @ManyToOne
    @JoinColumn(name = "idEtablissement")
    private Etablissement etablissement;

    @ManyToOne
    @JoinColumn(name = "idPatient")
    private Patient patient;

    @Column(name = "daty")
    private Timestamp daty;

    @OneToOne(mappedBy = "consultation")
    private Parametre parametre;

    @OneToOne(mappedBy = "consultation")
    private Ordonance ordonance;

    public Consultation() {
    }

    public Consultation(int id, Medecin medecin, Etablissement etablissement, Patient patient, Timestamp daty) {
        this.id = id;
        this.medecin = medecin;
        this.etablissement = etablissement;
        this.patient = patient;
        this.daty = daty;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Medecin getMedecin() {
        return medecin;
    }

    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }

    public Etablissement getEtablissement() {
        return etablissement;
    }

    public void setEtablissement(Etablissement etablissement) {
        this.etablissement = etablissement;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Timestamp getDaty() {
        return daty;
    }

    public void setDaty(Timestamp daty) {
        this.daty = daty;
    }

    public Parametre getParametre() {
        return parametre;
    }

    public void setParametre(Parametre parametre) {
        this.parametre = parametre;
        if (parametre != null && parametre.getConsultation() != this) {
            parametre.setConsultation(this);
        }
    }

    public Ordonance getOrdonance() {
        return ordonance;
    }

    public void setOrdonance(Ordonance ordonance) {
        this.ordonance = ordonance;
        if (ordonance != null && ordonance.getConsultation() != this) {
            ordonance.setConsultation(this);
        }
    }

}