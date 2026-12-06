package ga.inptic.stages.repository;

import ga.inptic.stages.entity.JournalStage;
import ga.inptic.stages.entity.Stage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JournalStageRepository extends JpaRepository<JournalStage, Long> {
    List<JournalStage> findByStageOrderBySemaineNumeroAsc(Stage stage);
    boolean existsByStageAndSemaineNumero(Stage stage, Integer semaineNumero);
}