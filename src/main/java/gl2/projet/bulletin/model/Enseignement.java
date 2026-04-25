package gl2.projet.bulletin.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Enseignement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private Integer coefficient;   // <-- correction ici
    private String description;
    @ManyToMany
    @JoinTable(
            name = "enseignement_enseignant",
            joinColumns = @JoinColumn(name = "enseignement_id"),
            inverseJoinColumns = @JoinColumn(name = "enseignant_id")
    )
    private List<Enseignant> enseignants;

    @ManyToMany(mappedBy = "enseignements")
    @JsonIgnore
    private List<Filiere> filieres = new ArrayList<>();

    public Enseignement() {}

    public Enseignement(String titre, Integer coefficient, String description) {
        this.titre = titre;
        this.coefficient = coefficient;
        this.description = description;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public Integer getCoefficient() { return coefficient; }
    public void setCoefficient(Integer coefficient) { this.coefficient = coefficient; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public List<Enseignant> getEnseignants() { return enseignants; }
    public void setEnseignants(List<Enseignant> enseignants) { this.enseignants = enseignants; }

    public List<Filiere> getFilieres() { return filieres; }
    public void setFilieres(List<Filiere> filieres) { this.filieres = filieres; }
}
