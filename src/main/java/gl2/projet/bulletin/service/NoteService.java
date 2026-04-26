package gl2.projet.bulletin.service;

import gl2.projet.bulletin.model.*;
import gl2.projet.bulletin.repository.*;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class NoteService {

    private final NoteRepository noteRepository;
    private final EtudiantRepository etudiantRepository;
    private final InscriptionRepository inscriptionRepository;
    private final EnseignantEnseignementRepository enseignantEnseignementRepository;

    public NoteService(NoteRepository noteRepository,
                       EtudiantRepository etudiantRepository,
                       InscriptionRepository inscriptionRepository,
                       EnseignantEnseignementRepository enseignantEnseignementRepository) {
        this.noteRepository = noteRepository;
        this.etudiantRepository = etudiantRepository;
        this.inscriptionRepository = inscriptionRepository;
        this.enseignantEnseignementRepository = enseignantEnseignementRepository;
    }

    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    public Note addNote(Note note, Long enseignantId) {
        EnseignantEnseignement ee = enseignantEnseignementRepository
                .findByEnseignantIdAndEnseignementId(enseignantId, note.getEnseignement().getId());

        if (ee == null) {
            throw new RuntimeException("Ce professeur n'est pas assigné à cet enseignement !");
        }

        // Chercher si une note existe déjà pour cet étudiant et cet enseignement
        List<Note> notesExistantes = noteRepository.findByEtudiantId(note.getEtudiant().getId());
        Note noteExistante = notesExistantes.stream()
                .filter(n -> n.getEnseignement().getId().equals(note.getEnseignement().getId()))
                .findFirst()
                .orElse(null);

        if (noteExistante != null) {
            // Mettre à jour la note existante
            switch (ee.getTypeIntervention()) {
                case TP:
                    noteExistante.setNoteTp(note.getNoteTp());
                    break;
                case COURS:
                    noteExistante.setNoteDs(note.getNoteDs());
                    noteExistante.setNoteExamen(note.getNoteExamen());
                    break;
            }
            return noteRepository.save(noteExistante);
        } else {
            // Créer une nouvelle note
            switch (ee.getTypeIntervention()) {
                case TP:
                    note.setNoteDs(null);
                    note.setNoteExamen(null);
                    break;
                case COURS:
                    note.setNoteTp(null);
                    break;
            }
            return noteRepository.save(note);
        }
    }

    public Note updateNote(Long id, Note newNote) {
        return noteRepository.findById(id)
                .map(note -> {
                    note.setNoteDs(newNote.getNoteDs());
                    note.setNoteTp(newNote.getNoteTp());
                    note.setNoteExamen(newNote.getNoteExamen());
                    note.setSession(newNote.getSession());
                    return noteRepository.save(note);
                })
                .orElseThrow(() -> new RuntimeException("Note introuvable"));
    }

    public void deleteNote(Long id) {
        noteRepository.deleteById(id);
    }

    public List<Note> getNotesByEtudiant(Long etudiantId) {
        return noteRepository.findByEtudiantId(etudiantId);
    }

    public BulletinDTO getBulletin(Long etudiantId) {
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() -> new RuntimeException("Étudiant introuvable"));

        Inscription inscription = inscriptionRepository.findAll()
                .stream()
                .filter(i -> i.getEtudiant().getId().equals(etudiantId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Étudiant non inscrit dans une filière"));

        Filiere filiere = inscription.getFiliere();
        List<Note> notes = noteRepository.findByEtudiantId(etudiantId);

        List<BulletinDTO.NoteDTO> noteDTOs = new ArrayList<>();
        for (Enseignement enseignement : filiere.getEnseignements()) {
            Note noteExistante = notes.stream()
                    .filter(n -> n.getEnseignement().getId().equals(enseignement.getId()))
                    .findFirst()
                    .orElse(null);

            if (noteExistante != null) {
                noteDTOs.add(new BulletinDTO.NoteDTO(
                        enseignement.getTitre(),
                        enseignement.getCoefficient(),
                        noteExistante.getNoteDs(),
                        noteExistante.getNoteTp(),
                        noteExistante.getNoteExamen()
                ));
            } else {
                noteDTOs.add(new BulletinDTO.NoteDTO(
                        enseignement.getTitre(),
                        enseignement.getCoefficient(),
                        null, null, null
                ));
            }
        }

        return new BulletinDTO(
                etudiant.getPrenom() + " " + etudiant.getNom(),
                filiere.getNom(),
                noteDTOs
        );
    }
}