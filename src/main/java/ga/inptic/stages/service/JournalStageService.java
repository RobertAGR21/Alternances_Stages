package ga.inptic.stages.service;

import ga.inptic.stages.dto.JournalStageFormDto;
import ga.inptic.stages.entity.JournalStage;
import ga.inptic.stages.entity.Stage;
import ga.inptic.stages.exception.RegleMetierException;
import ga.inptic.stages.repository.JournalStageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class JournalStageService {

    private final JournalStageRepository journalStageRepository;
    private final StageService stageService;
    private final JournalActionService journalActionService;

    public JournalStageService(JournalStageRepository journalStageRepository,
                               StageService stageService,
                               JournalActionService journalActionService) {
        this.journalStageRepository = journalStageRepository;
        this.stageService = stageService;
        this.journalActionService = journalActionService;
    }

    @Transactional(readOnly = true)
    public List<JournalStage> listerParStage(Long stageId) {
        Stage stage = stageService.trouverParId(stageId);
        return journalStageRepository.findByStageOrderBySemaineNumeroAsc(stage);
    }

    @Transactional
    public JournalStage ajouterEntree(JournalStageFormDto dto, String acteur) {
        Stage stage = stageService.trouverParId(dto.getStageId());

        if (journalStageRepository.existsByStageAndSemaineNumero(stage, dto.getSemaineNumero())) {
            throw new RegleMetierException("Une entrée existe déjà pour la semaine " + dto.getSemaineNumero() + " de ce stage.");
        }

        JournalStage entree = new JournalStage();
        entree.setStage(stage);
        entree.setSemaineNumero(dto.getSemaineNumero());
        entree.setDateDebutSemaine(dto.getDateDebutSemaine());
        entree.setResumeActivites(dto.getResumeActivites().trim());
        entree.setCompetencesAcquises(dto.getCompetencesAcquises());
        entree.setDifficultes(dto.getDifficultes());
        entree.setDateSaisie(LocalDateTime.now());

        JournalStage sauvegardee = journalStageRepository.save(entree);
        journalActionService.enregistrerAction(acteur, "AJOUT_JOURNAL_STAGE",
                "Semaine " + dto.getSemaineNumero() + " ajoutée pour le stage #" + stage.getId());
        return sauvegardee;
    }
}