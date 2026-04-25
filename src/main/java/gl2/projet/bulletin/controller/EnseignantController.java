package gl2.projet.bulletin.controller;

import gl2.projet.bulletin.model.Enseignant;
import gl2.projet.bulletin.repository.EnseignantRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enseignants")
public class EnseignantController {

    private final EnseignantRepository enseignantRepository;

    public EnseignantController(EnseignantRepository enseignantRepository) {
        this.enseignantRepository = enseignantRepository;
    }

    // 🔹 GET : récupérer tous les enseignants
    @GetMapping
    public List<Enseignant> getAllEnseignants() {
        return enseignantRepository.findAll();
    }

    // 🔹 GET : récupérer un enseignant par ID
    @GetMapping("/{id}")
    public ResponseEntity<Enseignant> getEnseignantById(@PathVariable Long id) {
        return enseignantRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔹 POST : ajouter un enseignant
    @PostMapping
    public Enseignant addEnseignant(@RequestBody Enseignant enseignant) {
        return enseignantRepository.save(enseignant);
    }

    // 🔹 PUT : mettre à jour un enseignant
    @PutMapping("/{id}")
    public ResponseEntity<Enseignant> updateEnseignant(@PathVariable Long id, @RequestBody Enseignant updatedEnseignant) {
        return enseignantRepository.findById(id)
                .map(existingEnseignant -> {
                    existingEnseignant.setNom(updatedEnseignant.getNom());
                    existingEnseignant.setPrenom(updatedEnseignant.getPrenom());
                    existingEnseignant.setEmail(updatedEnseignant.getEmail());
                    existingEnseignant.setGrade(updatedEnseignant.getGrade());
                    existingEnseignant.setTypeIntervention(updatedEnseignant.getTypeIntervention());
                    return ResponseEntity.ok(enseignantRepository.save(existingEnseignant));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔹 DELETE : supprimer un enseignant
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnseignant(@PathVariable Long id) {
        if (enseignantRepository.existsById(id)) {
            enseignantRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
