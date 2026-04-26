package gl2.projet.bulletin.model;

import java.util.List;

public class BulletinDTO {

    private String etudiant;
    private String filiere;
    private List<NoteDTO> notes;

    public BulletinDTO(String etudiant, String filiere, List<NoteDTO> notes) {
        this.etudiant = etudiant;
        this.filiere = filiere;
        this.notes = notes;
    }

    public String getEtudiant() { return etudiant; }
    public String getFiliere() { return filiere; }
    public List<NoteDTO> getNotes() { return notes; }

    // Classe interne NoteDTO
    public static class NoteDTO {
        private String matiere;
        private Integer coefficient;
        private Double noteDs;
        private Double noteTp;
        private Double noteExamen;
        private Double moyenne;

        public NoteDTO(String matiere, Integer coefficient,
                       Double noteDs, Double noteTp, Double noteExamen) {
            this.matiere = matiere;
            this.coefficient = coefficient;
            this.noteDs = noteDs;
            this.noteTp = noteTp;
            this.noteExamen = noteExamen;
            this.moyenne = calculerMoyenne(noteDs, noteTp, noteExamen);
        }

        private Double calculerMoyenne(Double ds, Double tp, Double examen) {
            if (examen == null) return null;
            double somme = 0;
            double poids = 0;
            if (ds != null) { somme += ds * 0.2; poids += 0.2; }
            if (tp != null) { somme += tp * 0.2; poids += 0.2; }
            somme += examen * (1 - poids);
            return Math.round(somme * 100.0) / 100.0;
        }

        public String getMatiere() { return matiere; }
        public Integer getCoefficient() { return coefficient; }
        public Double getNoteDs() { return noteDs; }
        public Double getNoteTp() { return noteTp; }
        public Double getNoteExamen() { return noteExamen; }
        public Double getMoyenne() { return moyenne; }
    }
}