package ga.inptic.stages.service;

import ga.inptic.stages.dto.AffectationStageDto;
import ga.inptic.stages.entity.*;
import ga.inptic.stages.exception.RegleMetierException;
import ga.inptic.stages.exception.RessourceIntrouvableException;
import ga.inptic.stages.repository.CandidatureRepository;
import ga.inptic.stages.repository.EncadreurRepository;
import ga.inptic.stages.repository.EtudiantRepository;
import ga.inptic.stages.repository.StageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StageService {

    private final StageRepository stageRepository;
    private final CandidatureRepository candidatureRepository;
    private final EncadreurRepository encadreurRepository;
    private final EtudiantRepository etudiantRepository;
    private final JournalActionService journalActionService;

    public StageService(StageRepository stageRepository,
                        CandidatureRepository candidatureRepository,
                        EncadreurRepository encadreurRepository,
                        EtudiantRepository etudiantRepository,
                        JournalActionService journalActionService) {
        this.stageRepository = stageRepository;
        this.candidatureRepository = candidatureRepository;
        this.encadreurRepository = encadreurRepository;
        this.etudiantRepository = etudiantRepository;
        this.journalActionService = journalActionService;
    }

    @Transactional(readOnly = true)
    public List<Stage> listerTous() {
        return stageRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Stage> listerParEtudiant(Long etudiantId) {
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() -> new RessourceIntrouvableException("Étudiant introuvable (ID : " + etudiantId + ")."));
        return stageRepository.findByEtudiant(etudiant);
    }

    @Transactional(readOnly = true)
    public List<Stage> listerParEncadreur(Long encadreurId) {
        Encadreur encadreur = encadreurRepository.findById(encadreurId)
                .orElseThrow(() -> new RessourceIntrouvableException("Encadreur introuvable (ID : " + encadreurId + ")."));
        return stageRepository.findByEncadreur(encadreur);
    }

    @Transactional(readOnly = true)
    public Stage trouverParId(Long id) {
        return stageRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Stage introuvable (ID : " + id + ")."));
    }

    @Transactional
    public Stage affecterStage(AffectationStageDto dto, String acteur) {
        Candidature candidature = candidatureRepository.findById(dto.getCandidatureId())
                .orElseThrow(() -> new RessourceIntrouvableException("Candidature introuvable (ID : " + dto.getCandidatureId() + ")."));

        if (candidature.getStatut() != StatutCandidature.RETENUE) {
            throw new RegleMetierException("Un stage ne peut être créé qu'à partir d'une candidature au statut RETENUE.");
        }

        if (dto.getDateFin().isBefore(dto.getDateDebut())) {
            throw new RegleMetierException("La date de fin du stage doit être postérieure ou égale à la date de début.");
        }

        Etudiant etudiant = candidature.getEtudiant();

        // Règle R1 : Un étudiant ne peut avoir qu'un seul stage actif (EN_COURS) à la fois
        if (stageRepository.existsByEtudiantAndStatut(etudiant, StatutStage.EN_COURS)) {
            throw new RegleMetierException("L'étudiant " + etudiant.getMatricule() + " possède déjà un stage actif (EN_COURS).");
        }

        Encadreur encadreur = encadreurRepository.findById(dto.getEncadreurId())
                .orElseThrow(() -> new RessourceIntrouvableException("Encadreur introuvable (ID : " + dto.getEncadreurId() + ")."));

        Stage stage = new Stage();
        stage.setCandidature(candidature);
        stage.setEtudiant(etudiant);
        stage.setOffre(candidature.getOffre());
        stage.setEncadreur(encadreur);
        stage.setSujet(dto.getSujet().trim());
        stage.setDateDebut(dto.getDateDebut());
        stage.setDateFin(dto.getDateFin());
        stage.setStatut(StatutStage.EN_COURS);

        Stage sauvegarde = stageRepository.save(stage);
        journalActionService.enregistrerAction(acteur, "AFFECTATION_STAGE",
                "Stage #" + sauvegarde.getId() + " affecté à " + etudiant.getMatricule()
                        + " avec l'encadreur #" + encadreur.getId());
        return sauvegarde;
    }

    @Transactional
    public Stage changerStatut(Long stageId, StatutStage nouveauStatut, String acteur) {
        Stage stage = trouverParId(stageId);
        stage.setStatut(nouveauStatut);
        Stage misAJour = stageRepository.save(stage);

        journalActionService.enregistrerAction(acteur, "CHANGEMENT_STATUT_STAGE",
                "Stage #" + stageId + " passé au statut " + nouveauStatut);
        return misAJour;
    }
}