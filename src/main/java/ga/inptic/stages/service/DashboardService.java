package ga.inptic.stages.service;

import ga.inptic.stages.entity.StatutCandidature;
import ga.inptic.stages.entity.StatutStage;
import ga.inptic.stages.repository.CandidatureRepository;
import ga.inptic.stages.repository.EvaluationRepository;
import ga.inptic.stages.repository.OffreRepository;
import ga.inptic.stages.repository.StageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class DashboardService {

    private final OffreRepository offreRepository;
    private final CandidatureRepository candidatureRepository;
    private final StageRepository stageRepository;
    private final EvaluationRepository evaluationRepository;

    public DashboardService(OffreRepository offreRepository,
                            CandidatureRepository candidatureRepository,
                            StageRepository stageRepository,
                            EvaluationRepository evaluationRepository) {
        this.offreRepository = offreRepository;
        this.candidatureRepository = candidatureRepository;
        this.stageRepository = stageRepository;
        this.evaluationRepository = evaluationRepository;
    }

    @Transactional(readOnly = true)
    public Map<String, Long> obtenirIndicateurs() {
        Map<String, Long> stats = new LinkedHashMap<>();
        stats.put("offresOuvertes", (long) offreRepository.findByStatut("OUVERTE").size());
        stats.put("candidaturesEnAttente", candidatureRepository.countByStatut(StatutCandidature.EN_ATTENTE));
        stats.put("stagesEnCours", stageRepository.countByStatut(StatutStage.EN_COURS));
        stats.put("evaluationsEnregistrees", evaluationRepository.count());
        return stats;
    }
}
