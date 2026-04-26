package gl2.projet.bulletin.controller;

import gl2.projet.bulletin.model.Filiere;
import gl2.projet.bulletin.service.FiliereService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/filieres")
public class FiliereController {

    private final FiliereService filiereService;

    public FiliereController(FiliereService filiereService) {
        this.filiereService = filiereService;
    }

    @GetMapping
    public List<Filiere> getAllFilieres() {
        return filiereService.getAllFilieres();
    }

    @PostMapping
    public Filiere addFiliere(@RequestBody Filiere filiere) {
        return filiereService.addFiliere(filiere);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Filiere> updateFiliere(@PathVariable Long id, @RequestBody Filiere filiere) {
        return ResponseEntity.ok(filiereService.updateFiliere(id, filiere));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFiliere(@PathVariable Long id) {
        filiereService.deleteFiliere(id);
        return ResponseEntity.noContent().build();
    }

    // Lier un enseignement à une filière
    @PostMapping("/{filiereId}/enseignements/{enseignementId}")
    public ResponseEntity<Filiere> addEnseignementToFiliere(
            @PathVariable Long filiereId,
            @PathVariable Long enseignementId) {
        return ResponseEntity.ok(filiereService.addEnseignementToFiliere(filiereId, enseignementId));
    }
}