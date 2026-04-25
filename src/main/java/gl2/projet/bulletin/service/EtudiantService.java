package gl2.projet.bulletin.service;

import gl2.projet.bulletin.model.Etudiant;
import gl2.projet.bulletin.model.Filiere;
import gl2.projet.bulletin.model.Inscription;
import gl2.projet.bulletin.repository.EtudiantRepository;
import gl2.projet.bulletin.repository.FiliereRepository;
import gl2.projet.bulletin.repository.InscriptionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;
    private final FiliereRepository filiereRepository;
    private final InscriptionRepository inscriptionRepository;

    public EtudiantService(EtudiantRepository etudiantRepository,
                           FiliereRepository filiereRepository,
                           InscriptionRepository inscriptionRepository) {
        this.etudiantRepository = etudiantRepository;
        this.filiereRepository = filiereRepository;
        this.inscriptionRepository = inscriptionRepository;
    }

    // 🔹 Afficher tous les étudiants
    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }

    // 🔹 Afficher les étudiants d’une filière (via Inscription)
    public List<Etudiant> getEtudiantsByFiliere(Long filiereId) {
        return inscriptionRepository.findAll()
                .stream()
                .filter(ins -> ins.getFiliere().getId().equals(filiereId))
                .map(Inscription::getEtudiant)
                .collect(Collectors.toList());
    }

    // 🔹 Ajouter un étudiant dans une filière (via Inscription)
    public Inscription inscrireEtudiantDansFiliere(Long etudiantId, Long filiereId) {
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() -> new RuntimeException("Étudiant introuvable"));
        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new RuntimeException("Filière introuvable"));

        Inscription inscription = new Inscription(etudiant, filiere, LocalDate.now());
        return inscriptionRepository.save(inscription);
    }

    // 🔹 Supprimer un étudiant (et ses inscriptions)
    public void deleteEtudiant(Long id) {
        etudiantRepository.deleteById(id);
    }

    // 🔹 Mettre à jour un étudiant
    public Etudiant updateEtudiant(Long id, Etudiant newEtudiant) {
        return etudiantRepository.findById(id)
                .map(etudiant -> {
                    etudiant.setNom(newEtudiant.getNom());
                    etudiant.setPrenom(newEtudiant.getPrenom());
                    etudiant.setEmail(newEtudiant.getEmail());
                    return etudiantRepository.save(etudiant);
                })
                .orElseThrow(() -> new RuntimeException("Étudiant introuvable"));
    }
    public Etudiant addEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);

    }

}
