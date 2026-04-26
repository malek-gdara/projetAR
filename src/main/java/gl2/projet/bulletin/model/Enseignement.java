package gl2.projet.bulletin.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Enseignement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private Integer coefficient;
    private String description;

    @JsonIgnore
    @OneToMany(mappedBy = "enseignement")
    private List<EnseignantEnseignement> enseignantEnseignements;

    @ManyToMany(mappedBy = "enseignements")
    @JsonIgnore
    private List<Filiere> filieres = new ArrayList<>();

    public Enseignement() {}

    public Enseignement(String titre, Integer coefficient, String description) {
        this.titre = titre;
        this.coefficient = coefficient;
        this.description = description;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public Integer getCoefficient() { return coefficient; }
    public void setCoefficient(Integer coefficient) { this.coefficient = coefficient; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<EnseignantEnseignement> getEnseignantEnseignements() { return enseignantEnseignements; }
    public void setEnseignantEnseignements(List<EnseignantEnseignement> enseignantEnseignements) { this.enseignantEnseignements = enseignantEnseignements; }

    public List<Filiere> getFilieres() { return filieres; }
    public void setFilieres(List<Filiere> filieres) { this.filieres = filieres; }
}