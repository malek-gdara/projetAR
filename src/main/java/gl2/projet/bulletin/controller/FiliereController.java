package gl2.projet.bulletin.controller;

import gl2.projet.bulletin.model.Filiere;
import gl2.projet.bulletin.repository.FiliereRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/filieres")
public class FiliereController {

    private final FiliereRepository filiereRepository;

    public FiliereController(FiliereRepository filiereRepository) {
        this.filiereRepository = filiereRepository;
    }

    @GetMapping
    public List<Filiere> getAllFilieres() {
        return filiereRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Filiere> getFiliereById(@PathVariable Long id) {
        return filiereRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Filiere addFiliere(@RequestBody Filiere filiere) {
        return filiereRepository.save(filiere);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Filiere> updateFiliere(@PathVariable Long id, @RequestBody Filiere newFiliere) {
        return filiereRepository.findById(id)
                .map(filiere -> {
                    filiere.setNom(newFiliere.getNom());
                    return ResponseEntity.ok(filiereRepository.save(filiere));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFiliere(@PathVariable Long id) {
        filiereRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
