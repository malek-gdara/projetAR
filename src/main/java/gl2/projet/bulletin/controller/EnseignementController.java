package gl2.projet.bulletin.controller;

import gl2.projet.bulletin.model.Enseignement;
import gl2.projet.bulletin.repository.EnseignementRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enseignements")
public class EnseignementController {

    private final EnseignementRepository enseignementRepository;

    public EnseignementController(EnseignementRepository enseignementRepository) {
        this.enseignementRepository = enseignementRepository;
    }

    @GetMapping
    public List<Enseignement> getAllEnseignements() {
        return enseignementRepository.findAll();
    }

    @PostMapping
    public Enseignement addEnseignement(@RequestBody Enseignement enseignement) {
        return enseignementRepository.save(enseignement);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnseignement(@PathVariable Long id) {
        enseignementRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
