package gl2.projet.bulletin.controller;

import gl2.projet.bulletin.model.Enseignement;
import gl2.projet.bulletin.service.EnseignementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/enseignements")
public class EnseignementController {

    private final EnseignementService enseignementService;

    public EnseignementController(EnseignementService enseignementService) {
        this.enseignementService = enseignementService;
    }

    // GET : afficher tous les enseignements
    @GetMapping
    public List<Enseignement> getAllEnseignements() {
        return enseignementService.getAllEnseignements();
    }

    // POST : ajouter un enseignement
    @PostMapping
    public Enseignement addEnseignement(@RequestBody Enseignement enseignement) {
        return enseignementService.addEnseignement(enseignement);
    }

    // PUT : modifier un enseignement
    @PutMapping("/{id}")
    public ResponseEntity<Enseignement> updateEnseignement(@PathVariable Long id, @RequestBody Enseignement enseignement) {
        return ResponseEntity.ok(enseignementService.updateEnseignement(id, enseignement));
    }

    // DELETE : supprimer un enseignement
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnseignement(@PathVariable Long id) {
        enseignementService.deleteEnseignement(id);
        return ResponseEntity.noContent().build();
    }
}