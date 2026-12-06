package ga.inptic.stages.service;

import ga.inptic.stages.dto.EvaluationFormDto;
import ga.inptic.stages.entity.Evaluation;
import ga.inptic.stages.entity.Stage;
import ga.inptic.stages.entity.StatutStage;
import ga.inptic.stages.exception.RegleMetierException;
import ga.inptic.stages.repository.EvaluationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EvaluationService {

    private final EvaluationRepository evaluationRepository;
    private final StageService stageService;
    private final JournalActionService journalActionService;

    public EvaluationService(EvaluationRepository evaluationRepository,
                             StageService stageService,
                             JournalActionService journalActionService) {
        this.evaluationRepository = evaluationRepository;
        this.stageService = stageService;
        this.journalActionService = journalActionService;
    }

    @Transactional(readOnly = true)
    public List<Evaluation> listerParStage(Long stageId) {
        Stage stage = stageService.trouverParId(stageId);
        return evaluationRepository.findByStage(stage);
    }

    @Transactional
    public Evaluation enregistrerEvaluation(EvaluationFormDto dto, String acteur) {
        Stage stage = stageService.trouverParId(dto.getStageId());

        // Règle R3 : Un stage ne peut être évalué qu'après sa fin
        boolean stageTermine = stage.getStatut() == StatutStage.TERMINE
                || (stage.getDateFin() != null && LocalDate.now().isAfter(stage.getDateFin()));
        if (!stageTermine) {
            throw new RegleMetierException("Le stage ne peut pas être évalué avant sa fin (statut actuel : "
                    + stage.getStatut() + ", date de fin : " + stage.getDateFin() + ").");
        }

        if (evaluationRepository.existsByStageAndTypeEvaluateur(stage, dto.getTypeEvaluateur())) {
            throw new RegleMetierException("Une évaluation de type " + dto.getTypeEvaluateur()
                    + " existe déjà pour ce stage.");
        }

        Evaluation evaluation = new Evaluation();
        evaluation.setStage(stage);
        evaluation.setTypeEvaluateur(dto.getTypeEvaluateur());
        evaluation.setNoteTechnique(dto.getNoteTechnique());
        evaluation.setNoteComportement(dto.getNoteComportement());
        evaluation.setCommentaire(dto.getCommentaire().trim());
        evaluation.setDateEvaluation(LocalDateTime.now());

        Evaluation sauvegardee = evaluationRepository.save(evaluation);
        journalActionService.enregistrerAction(acteur, "EVALUATION_STAGE",
                "Évaluation (" + dto.getTypeEvaluateur() + ") enregistrée pour le stage #" + stage.getId());
        return sauvegardee;
    }
}