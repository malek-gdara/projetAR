package gl2.projet.bulletin.controller;

import gl2.projet.bulletin.model.BulletinDTO;
import gl2.projet.bulletin.model.Note;
import gl2.projet.bulletin.service.NoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    // GET : toutes les notes
    @GetMapping
    public List<Note> getAllNotes() {
        return noteService.getAllNotes();
    }

    // GET : notes d'un étudiant
    @GetMapping("/etudiant/{etudiantId}")
    public List<Note> getNotesByEtudiant(@PathVariable Long etudiantId) {
        return noteService.getNotesByEtudiant(etudiantId);
    }

    // GET : bulletin complet d'un étudiant
    @GetMapping("/bulletin/{etudiantId}")
    public BulletinDTO getBulletin(@PathVariable Long etudiantId) {
        return noteService.getBulletin(etudiantId);
    }

    // POST : prof saisit une note
    @PostMapping("/enseignant/{enseignantId}")
    public Note addNote(@RequestBody Note note, @PathVariable Long enseignantId) {
        return noteService.addNote(note, enseignantId);
    }

    // PUT : modifier une note
    @PutMapping("/{id}")
    public ResponseEntity<Note> updateNote(@PathVariable Long id, @RequestBody Note note) {
        return ResponseEntity.ok(noteService.updateNote(id, note));
    }

    // DELETE : supprimer une note
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNote(@PathVariable Long id) {
        noteService.deleteNote(id);
        return ResponseEntity.noContent().build();
    }
}