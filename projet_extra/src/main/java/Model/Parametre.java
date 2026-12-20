package Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.OneToOne;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name = "parametre")
public class Parametre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "poids")
    private double poids;

    @Column(name = "temperature")
    private double temperature;

    @Column(name = "tension_val1")
    private double tension_val1;

     @Column(name = "tension_val2")
    private double tension_val2;

    @Column(name = "pulsation")
    private int pulsation;

    @JsonIgnore
    @OneToOne
    @JoinColumn(name = "idConsultation")
    private Consultation consultation;

    public Parametre() {
    }

    public Parametre(int id, double poids, double temperature, double tension_val1, double tension_val2, int pulsation,
            Consultation consultation) {
        this.id = id;
        this.poids = poids;
        this.temperature = temperature;
        this.tension_val1 = tension_val1;
        this.tension_val2 = tension_val2;
        this.pulsation = pulsation;
        this.consultation = consultation;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getPoids() {
        return poids;
    }

    public void setPoids(double poids) {
        this.poids = poids;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public double getTension_val1() {
        return tension_val1;
    }

    public void setTension_val1(double tension_val1) {
        this.tension_val1 = tension_val1;
    }

    public double getTension_val2() {
        return tension_val2;
    }

    public void setTension_val2(double tension_val2) {
        this.tension_val2 = tension_val2;
    }

    public int getPulsation() {
        return pulsation;
    }

    public void setPulsation(int pulsation) {
        this.pulsation = pulsation;
    }

    public Consultation getConsultation() {
        return consultation;
    }

    public void setConsultation(Consultation consultation) {
        this.consultation = consultation;
    }
}