package gl2.projet.bulletin.model;


import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Inscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relation vers l'étudiant
    @ManyToOne
    private Etudiant etudiant;

    // Relation vers la filière
    @ManyToOne
    private Filiere filiere;

    // Date d'inscription
    private LocalDate dateInscription;

    public Inscription() {}

    public Inscription(Etudiant etudiant, Filiere filiere, LocalDate dateInscription) {
        if (etudiant == null) {
            throw new IllegalArgumentException("Un étudiant doit être fourni !");
        }
        if (filiere == null) {
            throw new IllegalArgumentException("Une filière doit être fournie !");
        }
        this.etudiant = etudiant;
        this.filiere = filiere;
        this.dateInscription = dateInscription;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }
    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public Filiere getFiliere() {
        return filiere;
    }
    public void setFiliere(Filiere filiere) {
        this.filiere = filiere;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }
    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
    }
}
