package gl2.projet.bulletin.controller;

import gl2.projet.bulletin.model.Etudiant;
import gl2.projet.bulletin.model.Inscription;
import gl2.projet.bulletin.service.EtudiantService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    private final EtudiantService etudiantService;

    public EtudiantController(EtudiantService etudiantService) {
        this.etudiantService = etudiantService;
    }

    // 🔹 GET : afficher tous les étudiants
    @GetMapping
    public List<Etudiant> getAllEtudiants() {
        return etudiantService.getAllEtudiants();
    }

    // 🔹 GET : afficher les étudiants d’une filière
    @GetMapping("/filiere/{filiereId}")
    public List<Etudiant> getEtudiantsByFiliere(@PathVariable Long filiereId) {
        return etudiantService.getEtudiantsByFiliere(filiereId);
    }

    // 🔹 POST : ajouter un étudiant
    @PostMapping
    public Etudiant addEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.addEtudiant(etudiant);
    }

    // 🔹 POST : inscrire un étudiant dans une filière
    @PostMapping("/{etudiantId}/inscrire/{filiereId}")
    public Inscription inscrireEtudiantDansFiliere(@PathVariable Long etudiantId, @PathVariable Long filiereId) {
        return etudiantService.inscrireEtudiantDansFiliere(etudiantId, filiereId);
    }

    // 🔹 PUT : mise à jour complète d’un étudiant
    @PutMapping("/{id}")
    public ResponseEntity<Etudiant> updateEtudiant(@PathVariable Long id, @RequestBody Etudiant etudiant) {
        return ResponseEntity.ok(etudiantService.updateEtudiant(id, etudiant));
    }



    // 🔹 DELETE : supprimer un étudiant
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEtudiant(@PathVariable Long id) {
        etudiantService.deleteEtudiant(id);
        return ResponseEntity.noContent().build();
    }
}
