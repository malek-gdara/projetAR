package gl2.projet.bulletin.service;

import gl2.projet.bulletin.model.Enseignant;
import gl2.projet.bulletin.model.EnseignantEnseignement;
import gl2.projet.bulletin.model.Enseignement;
import gl2.projet.bulletin.model.TypeIntervention;
import gl2.projet.bulletin.repository.EnseignantEnseignementRepository;
import gl2.projet.bulletin.repository.EnseignantRepository;
import gl2.projet.bulletin.repository.EnseignementRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EnseignantService {

    private final EnseignantRepository enseignantRepository;
    private final EnseignementRepository enseignementRepository;
    private final EnseignantEnseignementRepository enseignantEnseignementRepository;

    public EnseignantService(EnseignantRepository enseignantRepository,
                             EnseignementRepository enseignementRepository,
                             EnseignantEnseignementRepository enseignantEnseignementRepository) {
        this.enseignantRepository = enseignantRepository;
        this.enseignementRepository = enseignementRepository;
        this.enseignantEnseignementRepository = enseignantEnseignementRepository;
    }

    public List<Enseignant> getAllEnseignants() {
        return enseignantRepository.findAll();
    }

    public Enseignant addEnseignant(Enseignant enseignant) {
        return enseignantRepository.save(enseignant);
    }

    public Enseignant updateEnseignant(Long id, Enseignant newEnseignant) {
        return enseignantRepository.findById(id)
                .map(enseignant -> {
                    enseignant.setNom(newEnseignant.getNom());
                    enseignant.setPrenom(newEnseignant.getPrenom());
                    enseignant.setEmail(newEnseignant.getEmail());
                    enseignant.setGrade(newEnseignant.getGrade());
                    return enseignantRepository.save(enseignant);
                })
                .orElseThrow(() -> new RuntimeException("Enseignant introuvable"));
    }

    public void deleteEnseignant(Long id) {
        enseignantRepository.deleteById(id);
    }

    // Assigner un prof à un enseignement avec son type d'intervention
    public EnseignantEnseignement assignerProfAEnseignement(Long enseignantId,
                                                            Long enseignementId,
                                                            TypeIntervention typeIntervention) {
        Enseignant enseignant = enseignantRepository.findById(enseignantId)
                .orElseThrow(() -> new RuntimeException("Enseignant introuvable"));
        Enseignement enseignement = enseignementRepository.findById(enseignementId)
                .orElseThrow(() -> new RuntimeException("Enseignement introuvable"));

        EnseignantEnseignement ee = new EnseignantEnseignement(enseignant, enseignement, typeIntervention);
        return enseignantEnseignementRepository.save(ee);
    }
    public EnseignantEnseignement getEnseignantEnseignement(Long enseignantId, Long enseignementId) {
        return enseignantEnseignementRepository
                .findByEnseignantIdAndEnseignementId(enseignantId, enseignementId);
    }
}