package Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "ordonance_fille")
public class OrdonanceFille {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "idOrdonance", nullable = false)
    private Ordonance ordonance;

    @ManyToOne
    @JoinColumn(name = "idMedicament", nullable = false)
    private Medicament medicament;

    @Column(name = "matin", nullable = true)
    private double matin;

    @Column(name = "midi", nullable = true)
    private double midi;

    @Column(name = "soir", nullable = true)
    private double soir;

    @Column(name = "duree", nullable = false)
    private int duree;

    public OrdonanceFille() {
    }

    public OrdonanceFille(int id, Ordonance ordonance, Medicament medicament, double matin, double midi,
            double soir, int duree) {
        this.id = id;
        this.ordonance = ordonance;
        this.medicament = medicament;
        this.matin = matin;
        this.midi = midi;
        this.soir = soir;
        this.duree = duree;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Ordonance getOrdonance() {
        return ordonance;
    }

    public void setOrdonance(Ordonance ordonance) {
        this.ordonance = ordonance;
    }

    public Medicament getMedicament() {
        return medicament;
    }

    public void setMedicament(Medicament medicament) {
        this.medicament = medicament;
    }

    public double getMatin() {
        return matin;
    }

    public void setMatin(double matin) {
        this.matin = matin;
    }

    public double getMidi() {
        return midi;
    }

    public void setMidi(double midi) {
        this.midi = midi;
    }

    public double getSoir() {
        return soir;
    }

    public void setSoir(double soir) {
        this.soir = soir;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }
}