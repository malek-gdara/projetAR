package gl2.projet.bulletin.model;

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
    // Grade académique (Professeur, Maître assistant, etc.)
    private String grade;

    @Enumerated(EnumType.STRING)
    private TypeIntervention typeIntervention; // COURS, TD ou TP

    @ManyToMany(mappedBy = "enseignants")
    private List<Enseignement> enseignements;

    // Constructeurs
    public Enseignant() {}

    public Enseignant(String nom, String prenom, String email, TypeIntervention typeIntervention) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.typeIntervention = typeIntervention;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public TypeIntervention getTypeIntervention() {
        return typeIntervention;
    }

    public void setTypeIntervention(TypeIntervention typeIntervention) {
        this.typeIntervention = typeIntervention;
    }

    public List<Enseignement> getEnseignements() {
        return enseignements;
    }

    public void setEnseignements(List<Enseignement> enseignements) {
        this.enseignements = enseignements;
    }
    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}
