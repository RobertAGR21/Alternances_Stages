package ga.inptic.stages.service;

import ga.inptic.stages.dto.OffreFormDto;
import ga.inptic.stages.entity.Entreprise;
import ga.inptic.stages.entity.Offre;
import ga.inptic.stages.exception.RegleMetierException;
import ga.inptic.stages.exception.RessourceIntrouvableException;
import ga.inptic.stages.repository.EntrepriseRepository;
import ga.inptic.stages.repository.OffreRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class OffreService {

    private final OffreRepository offreRepository;
    private final EntrepriseRepository entrepriseRepository;
    private final JournalActionService journalActionService;

    public OffreService(OffreRepository offreRepository,
                        EntrepriseRepository entrepriseRepository,
                        JournalActionService journalActionService) {
        this.offreRepository = offreRepository;
        this.entrepriseRepository = entrepriseRepository;
        this.journalActionService = journalActionService;
    }

    @Transactional(readOnly = true)
    public Page<Offre> rechercherOffres(String domaine, Integer dureeSemaines, int page, int size, String sortBy) {
        String champTri = (sortBy != null && !sortBy.isBlank()) ? sortBy : "datePublication";
        Pageable pageable = PageRequest.of(Math.max(0, page), Math.max(1, size), Sort.by(champTri).descending());

        boolean aDomaine = domaine != null && !domaine.isBlank();
        boolean aDuree = dureeSemaines != null && dureeSemaines > 0;
        String domaineFiltre = (domaine != null && !domaine.isBlank()) ? domaine.trim() : null;

        if (aDomaine && aDuree) {
            return offreRepository.findByDomaineContainingIgnoreCaseAndDureeSemaines(domaineFiltre, dureeSemaines, pageable);
        } else if (aDomaine) {
            return offreRepository.findByDomaineContainingIgnoreCase(domaineFiltre, pageable);
        } else if (aDuree) {
            return offreRepository.findByDureeSemaines(dureeSemaines, pageable);
        }
        return offreRepository.findAll(pageable);
    }

    @Transactional(readOnly = true)
    public Offre trouverParId(Long id) {
        return offreRepository.findById(id)
                .orElseThrow(() -> new RessourceIntrouvableException("Offre introuvable (ID : " + id + ")."));
    }

    @Transactional
    public Offre creerOffre(OffreFormDto dto, Long entrepriseId, String acteur) {
        Entreprise entreprise = entrepriseRepository.findById(entrepriseId)
                .orElseThrow(() -> new RessourceIntrouvableException("Entreprise introuvable (ID : " + entrepriseId + ")."));

        if (dto.getDateExpiration().isBefore(LocalDate.now())) {
            throw new RegleMetierException("La date d'expiration d'une nouvelle offre ne peut pas être dans le passé.");
        }

        Offre offre = new Offre();
        offre.setEntreprise(entreprise);
        offre.setTitre(dto.getTitre().trim());
        offre.setDescription(dto.getDescription().trim());
        offre.setDomaine(dto.getDomaine().trim());
        offre.setDureeSemaines(dto.getDureeSemaines());
        offre.setDatePublication(LocalDate.now());
        offre.setDateExpiration(dto.getDateExpiration());
        offre.setStatut("OUVERTE");

        Offre sauvegardee = offreRepository.save(offre);
        journalActionService.enregistrerAction(acteur, "CREATION_OFFRE",
                "Offre créée : " + sauvegardee.getTitre() + " (ID : " + sauvegardee.getId() + ")");
        return sauvegardee;
    }

    @Transactional
    public Offre modifierOffre(Long id, OffreFormDto dto, String acteur) {
        Offre offre = trouverParId(id);
        offre.setTitre(dto.getTitre().trim());
        offre.setDescription(dto.getDescription().trim());
        offre.setDomaine(dto.getDomaine().trim());
        offre.setDureeSemaines(dto.getDureeSemaines());
        offre.setDateExpiration(dto.getDateExpiration());
        if (!dto.getDateExpiration().isBefore(LocalDate.now()) && "EXPIREE".equals(offre.getStatut())) {
            offre.setStatut("OUVERTE");
        }

        Offre modifiee = offreRepository.save(offre);
        journalActionService.enregistrerAction(acteur, "MODIFICATION_OFFRE",
                "Offre modifiée : " + modifiee.getTitre() + " (ID : " + modifiee.getId() + ")");
        return modifiee;
    }

    @Transactional
    public void supprimerOffre(Long id, String acteur) {
        Offre offre = trouverParId(id);
        offreRepository.delete(offre);
        journalActionService.enregistrerAction(acteur, "SUPPRESSION_OFFRE",
                "Offre supprimée : " + offre.getTitre() + " (ID : " + id + ")");
    }

    public boolean estExpiree(Offre offre) {
        return "EXPIREE".equalsIgnoreCase(offre.getStatut())
                || (offre.getDateExpiration() != null && offre.getDateExpiration().isBefore(LocalDate.now()));
    }
} 