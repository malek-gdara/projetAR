package gl2.projet.bulletin.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Filiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom; // GL, RT, IIA, IMI
    private String description;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "filiere_enseignement",
            joinColumns = @JoinColumn(name = "filiere_id"),
            inverseJoinColumns = @JoinColumn(name = "enseignement_id")
    )
    private List<Enseignement> enseignements = new ArrayList<>();


    public Filiere() {}

    public Filiere(String nom, String description) {
        this.nom = nom;
        this.description = description;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<Enseignement> getEnseignements() { return enseignements; }
    public void setEnseignements(List<Enseignement> enseignements) { this.enseignements = enseignements; }
}
