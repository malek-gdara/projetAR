package gl2.projet.bulletin.service;

import gl2.projet.bulletin.model.Enseignement;
import gl2.projet.bulletin.model.Filiere;
import gl2.projet.bulletin.repository.EnseignementRepository;
import gl2.projet.bulletin.repository.FiliereRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FiliereService {

    private final FiliereRepository filiereRepository;
    private final EnseignementRepository enseignementRepository;

    public FiliereService(FiliereRepository filiereRepository,
                          EnseignementRepository enseignementRepository) {
        this.filiereRepository = filiereRepository;
        this.enseignementRepository = enseignementRepository;
    }

    public List<Filiere> getAllFilieres() {
        return filiereRepository.findAll();
    }

    public Filiere addFiliere(Filiere filiere) {
        return filiereRepository.save(filiere);
    }

    public Filiere updateFiliere(Long id, Filiere newFiliere) {
        return filiereRepository.findById(id)
                .map(filiere -> {
                    filiere.setNom(newFiliere.getNom());
                    filiere.setDescription(newFiliere.getDescription());
                    return filiereRepository.save(filiere);
                })
                .orElseThrow(() -> new RuntimeException("Filière introuvable"));
    }

    public void deleteFiliere(Long id) {
        filiereRepository.deleteById(id);
    }

    public Filiere addEnseignementToFiliere(Long filiereId, Long enseignementId) {
        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new RuntimeException("Filière introuvable"));
        Enseignement enseignement = enseignementRepository.findById(enseignementId)
                .orElseThrow(() -> new RuntimeException("Enseignement introuvable"));
        filiere.getEnseignements().add(enseignement);
        return filiereRepository.save(filiere);
    }
}