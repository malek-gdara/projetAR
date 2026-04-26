package gl2.projet.bulletin.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class Enseignant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String email;
    private String grade;

    @JsonIgnore
    @OneToMany(mappedBy = "enseignant")
    private List<EnseignantEnseignement> enseignantEnseignements;

    public Enseignant() {}

    public Enseignant(String nom, String prenom, String email, String grade) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.grade = grade;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public List<EnseignantEnseignement> getEnseignantEnseignements() { return enseignantEnseignements; }
    public void setEnseignantEnseignements(List<EnseignantEnseignement> enseignantEnseignements) { this.enseignantEnseignements = enseignantEnseignements; }
}