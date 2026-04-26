package gl2.projet.bulletin.service;

import gl2.projet.bulletin.model.Enseignement;
import gl2.projet.bulletin.repository.EnseignementRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EnseignementService {

    private final EnseignementRepository enseignementRepository;

    public EnseignementService(EnseignementRepository enseignementRepository) {
        this.enseignementRepository = enseignementRepository;
    }

    public List<Enseignement> getAllEnseignements() {
        return enseignementRepository.findAll();
    }

    public Enseignement addEnseignement(Enseignement enseignement) {
        return enseignementRepository.save(enseignement);
    }

    public Enseignement updateEnseignement(Long id, Enseignement newEnseignement) {
        return enseignementRepository.findById(id)
                .map(enseignement -> {
                    enseignement.setTitre(newEnseignement.getTitre());
                    enseignement.setCoefficient(newEnseignement.getCoefficient());
                    enseignement.setDescription(newEnseignement.getDescription());
                    return enseignementRepository.save(enseignement);
                })
                .orElseThrow(() -> new RuntimeException("Enseignement introuvable"));
    }

    public void deleteEnseignement(Long id) {
        enseignementRepository.deleteById(id);
    }
}