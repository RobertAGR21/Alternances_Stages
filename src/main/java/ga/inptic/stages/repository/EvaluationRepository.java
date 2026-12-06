package ga.inptic.stages.repository;

import ga.inptic.stages.entity.Evaluation;
import ga.inptic.stages.entity.Stage;
import ga.inptic.stages.entity.TypeEvaluateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {
    List<Evaluation> findByStage(Stage stage);
    boolean existsByStageAndTypeEvaluateur(Stage stage, TypeEvaluateur typeEvaluateur);
}