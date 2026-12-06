package ga.inptic.stages.service;

import ga.inptic.stages.dto.CandidatureFormDto;
import ga.inptic.stages.entity.Candidature;
import ga.inptic.stages.entity.Etudiant;
import ga.inptic.stages.entity.Offre;
import ga.inptic.stages.entity.StatutCandidature;
import ga.inptic.stages.exception.RegleMetierException;
import ga.inptic.stages.exception.RessourceIntrouvableException;
import ga.inptic.stages.repository.CandidatureRepository;
import ga.inptic.stages.repository.EtudiantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class CandidatureService {

    private final CandidatureRepository candidatureRepository;
    private final OffreService offreService;
    private final EtudiantRepository etudiantRepository;
    private final JournalActionService journalActionService;

    private final Path uploadDir = Paths.get("uploads/cv");

    public CandidatureService(CandidatureRepository candidatureRepository,
                              OffreService offreService,
                              EtudiantRepository etudiantRepository,
                              JournalActionService journalActionService) {
        this.candidatureRepository = candidatureRepository;
        this.offreService = offreService;
        this.etudiantRepository = etudiantRepository;
        this.journalActionService = journalActionService;
    }

    @Transactional(readOnly = true)
    public List<Candidature> listerToutes() {
        return candidatureRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Candidature> listerParEtudiant(Long etudiantId) {
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() -> new RessourceIntrouvableException("Étudiant introuvable (ID : " + etudiantId + ")."));
        return candidatureRepository.findByEtudiant(etudiant);
    }

    @Transactional
    public Candidature postuler(CandidatureFormDto dto, Long etudiantId, String acteur) {
        Offre offre = offreService.trouverParId(dto.getOffreId());
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
                .orElseThrow(() -> new RessourceIntrouvableException("Étudiant introuvable (ID : " + etudiantId + ")."));

        // Règle R2 : Une offre expirée n'accepte plus de candidature
        if (offreService.estExpiree(offre)) {
            throw new RegleMetierException("Cette offre est expirée et n'accepte plus de candidature.");
        }

        if (candidatureRepository.existsByOffreAndEtudiant(offre, etudiant)) {
            throw new RegleMetierException("Vous avez déjà postulé à cette offre.");
        }

        MultipartFile fichierCv = dto.getCvFile();
        if (fichierCv == null || fichierCv.isEmpty()) {
            throw new RegleMetierException("Le dépôt d'un CV est obligatoire pour postuler.");
        }

        String nomOriginal = StringUtils.cleanPath(fichierCv.getOriginalFilename() != null ? fichierCv.getOriginalFilename() : "cv.pdf");
        String nomStockage = UUID.randomUUID() + "_" + nomOriginal;

        try {
            Files.createDirectories(uploadDir);
            Path cible = uploadDir.resolve(nomStockage);
            Files.copy(fichierCv.getInputStream(), cible);

            Candidature candidature = new Candidature();
            candidature.setOffre(offre);
            candidature.setEtudiant(etudiant);
            candidature.setDateCandidature(LocalDateTime.now());
            candidature.setCvNomFichier(nomOriginal);
            candidature.setCvChemin(cible.toString());
            candidature.setMessageMotivation(dto.getMessageMotivation());
            candidature.setStatut(StatutCandidature.EN_ATTENTE);

            Candidature sauvegardee = candidatureRepository.save(candidature);
            journalActionService.enregistrerAction(acteur, "DEPOT_CANDIDATURE",
                    "Candidature déposée par " + etudiant.getMatricule() + " sur l'offre #" + offre.getId());
            return sauvegardee;
        } catch (IOException e) {
            throw new RegleMetierException("Impossible d'enregistrer le fichier CV sur le serveur.");
        }
    }

    @Transactional
    public Candidature changerStatut(Long candidatureId, StatutCandidature nouveauStatut, String acteur) {
        Candidature candidature = candidatureRepository.findById(candidatureId)
                .orElseThrow(() -> new RessourceIntrouvableException("Candidature introuvable (ID : " + candidatureId + ")."));

        candidature.setStatut(nouveauStatut);
        Candidature miseAJour = candidatureRepository.save(candidature);

        journalActionService.enregistrerAction(acteur, "CHANGEMENT_STATUT_CANDIDATURE",
                "Candidature #" + candidatureId + " passée au statut " + nouveauStatut);
        return miseAJour;
    }
}