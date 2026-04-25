package gl2.projet.bulletin.controller;

import gl2.projet.bulletin.model.Note;
import gl2.projet.bulletin.repository.NoteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final NoteRepository noteRepository;

    public NoteController(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    // 🔹 GET : afficher toutes les notes
    @GetMapping
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    // 🔹 POST : ajouter une note
    @PostMapping
    public Note addNote(@RequestBody Note note) {
        return noteRepository.save(note);
    }

    // 🔹 PUT : mise à jour complète d’une note
    @PutMapping("/{id}")
    public ResponseEntity<Note> updateNote(@PathVariable Long id, @RequestBody Note newNote) {
        return noteRepository.findById(id)
                .map(note -> {
                    note.setNoteDs(newNote.getNoteDs());
                    note.setNoteTp(newNote.getNoteTp());
                    note.setNoteExamen(newNote.getNoteExamen());
                    note.setEtudiant(newNote.getEtudiant());
                    note.setEnseignement(newNote.getEnseignement());
                    return ResponseEntity.ok(noteRepository.save(note));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔹 DELETE : supprimer une note
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNote(@PathVariable Long id) {
        noteRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
