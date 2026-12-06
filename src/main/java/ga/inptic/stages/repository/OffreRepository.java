package ga.inptic.stages.repository;

import ga.inptic.stages.entity.Offre;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OffreRepository extends JpaRepository<Offre, Long> {
    Page<Offre> findByDomaineContainingIgnoreCase(String domaine, Pageable pageable);
    Page<Offre> findByDureeSemaines(Integer dureeSemaines, Pageable pageable);
    Page<Offre> findByDomaineContainingIgnoreCaseAndDureeSemaines(String domaine, Integer dureeSemaines, Pageable pageable);
    List<Offre> findByStatut(String statut);
}