package Model;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "ordonance")
public class Ordonance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @JsonIgnore
    @OneToOne
    @JoinColumn(name = "idConsultation", nullable = false)
    private Consultation consultation;

    @OneToMany(mappedBy = "ordonance", cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private List<OrdonanceFille> lignes = new ArrayList<>();

    

    public Ordonance() {
    }

    public Ordonance(int id, Consultation consultation) {
        this.id = id;
        this.consultation = consultation;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Consultation getConsultation() {
        return consultation;
    }

    public void setConsultation(Consultation consultation) {
        this.consultation = consultation;
    }

    public List<OrdonanceFille> getLignes() {
        return lignes;
    }

    public void setLignes(List<OrdonanceFille> lignes) {
        this.lignes = lignes;
    }
}