package gl2.projet.bulletin.repository;

import gl2.projet.bulletin.model.Enseignement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnseignementRepository extends JpaRepository<Enseignement, Long> {
}
