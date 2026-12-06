package ga.inptic.stages.repository;

import ga.inptic.stages.entity.Encadreur;
import ga.inptic.stages.entity.Etudiant;
import ga.inptic.stages.entity.Stage;
import ga.inptic.stages.entity.StatutStage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StageRepository extends JpaRepository<Stage, Long> {
    boolean existsByEtudiantAndStatut(Etudiant etudiant, StatutStage statut);
    List<Stage> findByEtudiant(Etudiant etudiant);
    List<Stage> findByEncadreur(Encadreur encadreur);
    long countByStatut(StatutStage statut);
}