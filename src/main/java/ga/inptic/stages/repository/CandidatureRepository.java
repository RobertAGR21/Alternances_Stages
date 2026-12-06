package ga.inptic.stages.repository;

import ga.inptic.stages.entity.Candidature;
import ga.inptic.stages.entity.Etudiant;
import ga.inptic.stages.entity.Offre;
import ga.inptic.stages.entity.StatutCandidature;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CandidatureRepository extends JpaRepository<Candidature, Long> {
    List<Candidature> findByEtudiant(Etudiant etudiant);
    List<Candidature> findByOffre(Offre offre);
    boolean existsByOffreAndEtudiant(Offre offre, Etudiant etudiant);
    long countByStatut(StatutCandidature statut);
}