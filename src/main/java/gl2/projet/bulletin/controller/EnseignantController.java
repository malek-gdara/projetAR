package gl2.projet.bulletin.controller;

import gl2.projet.bulletin.model.Enseignant;
import gl2.projet.bulletin.model.EnseignantEnseignement;
import gl2.projet.bulletin.model.TypeIntervention;
import gl2.projet.bulletin.repository.EnseignantRepository;
import gl2.projet.bulletin.service.EnseignantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/enseignants")
public class EnseignantController {

    private final EnseignantService enseignantService;
    private final EnseignantRepository enseignantRepository;

    public EnseignantController(EnseignantService enseignantService,
                                EnseignantRepository enseignantRepository) {
        this.enseignantService = enseignantService;
        this.enseignantRepository = enseignantRepository;
    }

    // GET : tous les enseignants
    @GetMapping
    public List<Enseignant> getAllEnseignants() {
        return enseignantService.getAllEnseignants();
    }

    // GET : un enseignant par ID
    @GetMapping("/{id}")
    public ResponseEntity<Enseignant> getEnseignantById(@PathVariable Long id) {
        return enseignantRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST : ajouter un enseignant
    @PostMapping
    public Enseignant addEnseignant(@RequestBody Enseignant enseignant) {
        return enseignantService.addEnseignant(enseignant);
    }

    // PUT : modifier un enseignant
    @PutMapping("/{id}")
    public ResponseEntity<Enseignant> updateEnseignant(@PathVariable Long id,
                                                       @RequestBody Enseignant enseignant) {
        return ResponseEntity.ok(enseignantService.updateEnseignant(id, enseignant));
    }

    // DELETE : supprimer un enseignant
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnseignant(@PathVariable Long id) {
        enseignantService.deleteEnseignant(id);
        return ResponseEntity.noContent().build();
    }

    // POST : assigner un prof à un enseignement avec type d'intervention
    @PostMapping("/{enseignantId}/assigner/{enseignementId}/{typeIntervention}")
    public ResponseEntity<EnseignantEnseignement> assignerProfAEnseignement(
            @PathVariable Long enseignantId,
            @PathVariable Long enseignementId,
            @PathVariable TypeIntervention typeIntervention) {
        return ResponseEntity.ok(
                enseignantService.assignerProfAEnseignement(enseignantId, enseignementId, typeIntervention)
        );
    }

    // GET : type d'intervention d'un prof pour un enseignement
    @GetMapping("/{enseignantId}/typeIntervention/{enseignementId}")
    public ResponseEntity<TypeIntervention> getTypeIntervention(
            @PathVariable Long enseignantId,
            @PathVariable Long enseignementId) {
        EnseignantEnseignement ee = enseignantService.getEnseignantEnseignement(enseignantId, enseignementId);
        if (ee == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(ee.getTypeIntervention());
    }

}