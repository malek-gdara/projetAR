package gl2.projet.bulletin.model;

import jakarta.persistence.*;

@Entity
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relations
    @ManyToOne
    private Etudiant etudiant;

    @ManyToOne
    private Enseignement enseignement;

    // Notes (wrappers pour accepter null)
    private Double noteDs;
    private Double noteTp;
    private Double noteExamen;

    private String session;

    public Note() {}

    public Note(Etudiant etudiant, Enseignement enseignement,
                Double noteDs, Double noteTp, Double noteExamen, String session) {
        if (etudiant == null) {
            throw new IllegalArgumentException("Un étudiant doit être fourni !");
        }
        if (enseignement == null) {
            throw new IllegalArgumentException("Un enseignement doit être fourni !");
        }
        if (noteDs != null && (noteDs < 0 || noteDs > 20)) {
            throw new IllegalArgumentException("La note de DS doit être comprise entre 0 et 20 !");
        }
        if (noteTp != null && (noteTp < 0 || noteTp > 20)) {
            throw new IllegalArgumentException("La note de TP doit être comprise entre 0 et 20 !");
        }
        if (noteExamen != null && (noteExamen < 0 || noteExamen > 20)) {
            throw new IllegalArgumentException("La note d'examen doit être comprise entre 0 et 20 !");
        }
        this.etudiant = etudiant;
        this.enseignement = enseignement;
        this.noteDs = noteDs;
        this.noteTp = noteTp;
        this.noteExamen = noteExamen;
        this.session = session;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant etudiant) { this.etudiant = etudiant; }

    public Enseignement getEnseignement() { return enseignement; }
    public void setEnseignement(Enseignement enseignement) { this.enseignement = enseignement; }

    public Double getNoteDs() { return noteDs; }
    public void setNoteDs(Double noteDs) { this.noteDs = noteDs; }

    public Double getNoteTp() { return noteTp; }
    public void setNoteTp(Double noteTp) { this.noteTp = noteTp; }

    public Double getNoteExamen() { return noteExamen; }
    public void setNoteExamen(Double noteExamen) { this.noteExamen = noteExamen; }

    public String getSession() { return session; }
    public void setSession(String session) { this.session = session; }
}
