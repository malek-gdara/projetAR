package gl2.projet.bulletin.model;

import jakarta.persistence.*;

@Entity
@Table(name = "enseignant_enseignement")
public class EnseignantEnseignement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "enseignant_id")
    private Enseignant enseignant;

    @ManyToOne
    @JoinColumn(name = "enseignement_id")
    private Enseignement enseignement;

    @Enumerated(EnumType.STRING)
    private TypeIntervention typeIntervention;

    public EnseignantEnseignement() {}

    public EnseignantEnseignement(Enseignant enseignant, Enseignement enseignement, TypeIntervention typeIntervention) {
        this.enseignant = enseignant;
        this.enseignement = enseignement;
        this.typeIntervention = typeIntervention;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Enseignant getEnseignant() { return enseignant; }
    public void setEnseignant(Enseignant enseignant) { this.enseignant = enseignant; }

    public Enseignement getEnseignement() { return enseignement; }
    public void setEnseignement(Enseignement enseignement) { this.enseignement = enseignement; }

    public TypeIntervention getTypeIntervention() { return typeIntervention; }
    public void setTypeIntervention(TypeIntervention typeIntervention) { this.typeIntervention = typeIntervention; }
}