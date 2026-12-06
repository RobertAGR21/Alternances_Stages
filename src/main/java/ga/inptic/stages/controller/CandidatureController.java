package ga.inptic.stages.controller;

import ga.inptic.stages.dto.CandidatureFormDto;
import ga.inptic.stages.entity.StatutCandidature;
import ga.inptic.stages.service.CandidatureService;
import ga.inptic.stages.service.OffreService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/candidatures")
public class CandidatureController {

    private final CandidatureService candidatureService;
    private final OffreService offreService;

    public CandidatureController(CandidatureService candidatureService,
                                 OffreService offreService) {
        this.candidatureService = candidatureService;
        this.offreService = offreService;
    }

    @GetMapping
    public String listerCandidatures(Model model) {
        model.addAttribute("candidatures", candidatureService.listerToutes());
        model.addAttribute("statuts", StatutCandidature.values());
        return "candidatures/liste";
    }

    @GetMapping("/postuler")
    public String formulaireCandidature(@RequestParam(required = false) Long offreId, Model model) {
        CandidatureFormDto form = new CandidatureFormDto();
        form.setOffreId(offreId);
        model.addAttribute("candidatureForm", form);
        model.addAttribute("offres", offreService.rechercherOffres(null, null, 0, 100, "datePublication").getContent());
        return "candidatures/formulaire";
    }

    @PostMapping("/postuler")
    public String deposerCandidature(@Valid @ModelAttribute("candidatureForm") CandidatureFormDto form,
                                     BindingResult bindingResult,
                                     @RequestParam(defaultValue = "1") Long etudiantId,
                                     Principal principal,
                                     RedirectAttributes redirectAttributes,
                                     Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("offres", offreService.rechercherOffres(null, null, 0, 100, "datePublication").getContent());
            return "candidatures/formulaire";
        }
        String acteur = principal != null ? principal.getName() : "ETUDIANT";
        candidatureService.postuler(form, etudiantId, acteur);
        redirectAttributes.addFlashAttribute("messageSucces", "Votre candidature a bien été enregistrée.");
        return "redirect:/candidatures";
    }

    @PostMapping("/{id}/statut")
    public String changerStatut(@PathVariable Long id,
                                @RequestParam StatutCandidature statut,
                                Principal principal,
                                RedirectAttributes redirectAttributes) {
        String acteur = principal != null ? principal.getName() : "RESPONSABLE_STAGES";
        candidatureService.changerStatut(id, statut, acteur);
        redirectAttributes.addFlashAttribute("messageSucces", "Statut de la candidature mis à jour.");
        return "redirect:/candidatures";
    }
}