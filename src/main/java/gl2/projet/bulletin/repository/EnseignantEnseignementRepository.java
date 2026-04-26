package gl2.projet.bulletin.repository;

import gl2.projet.bulletin.model.EnseignantEnseignement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EnseignantEnseignementRepository extends JpaRepository<EnseignantEnseignement, Long> {

    // Trouver les enseignements d'un enseignant
    List<EnseignantEnseignement> findByEnseignantId(Long enseignantId);

    // Trouver le type d'intervention d'un prof pour un enseignement
    EnseignantEnseignement findByEnseignantIdAndEnseignementId(Long enseignantId, Long enseignementId);
}