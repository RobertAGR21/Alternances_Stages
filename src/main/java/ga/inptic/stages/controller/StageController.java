package ga.inptic.stages.controller;

import ga.inptic.stages.dto.AffectationStageDto;
import ga.inptic.stages.entity.StatutCandidature;
import ga.inptic.stages.entity.StatutStage;
import ga.inptic.stages.repository.CandidatureRepository;
import ga.inptic.stages.repository.EncadreurRepository;
import ga.inptic.stages.service.StageService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/stages")
public class StageController {

    private final StageService stageService;
    private final CandidatureRepository candidatureRepository;
    private final EncadreurRepository encadreurRepository;

    public StageController(StageService stageService,
                           CandidatureRepository candidatureRepository,
                           EncadreurRepository encadreurRepository) {
        this.stageService = stageService;
        this.candidatureRepository = candidatureRepository;
        this.encadreurRepository = encadreurRepository;
    }

    @GetMapping
    public String listerStages(Model model) {
        model.addAttribute("stages", stageService.listerTous());
        model.addAttribute("statutsStage", StatutStage.values());
        return "stages/liste";
    }

    @GetMapping("/{id}")
    public String detailStage(@PathVariable Long id, Model model) {
        model.addAttribute("stage", stageService.trouverParId(id));
        model.addAttribute("statutsStage", StatutStage.values());
        return "stages/detail";
    }

    @GetMapping("/affecter")
    public String formulaireAffectation(Model model) {
        model.addAttribute("affectationForm", new AffectationStageDto());
        model.addAttribute("candidaturesRetenues",
                candidatureRepository.findAll().stream()
                        .filter(c -> c.getStatut() == StatutCandidature.RETENUE)
                        .toList());
        model.addAttribute("encadreurs", encadreurRepository.findAll());
        return "stages/affecter";
    }

    @PostMapping("/affecter")
    public String affecterStage(@Valid @ModelAttribute("affectationForm") AffectationStageDto form,
                                BindingResult bindingResult,
                                Principal principal,
                                RedirectAttributes redirectAttributes,
                                Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("candidaturesRetenues",
                    candidatureRepository.findAll().stream()
                            .filter(c -> c.getStatut() == StatutCandidature.RETENUE)
                            .toList());
            model.addAttribute("encadreurs", encadreurRepository.findAll());
            return "stages/affecter";
        }
        String acteur = principal != null ? principal.getName() : "RESPONSABLE_STAGES";
        stageService.affecterStage(form, acteur);
        redirectAttributes.addFlashAttribute("messageSucces", "Le stage a bien été affecté.");
        return "redirect:/stages";
    }

    @PostMapping("/{id}/statut")
    public String changerStatut(@PathVariable Long id,
                                @RequestParam StatutStage statut,
                                Principal principal,
                                RedirectAttributes redirectAttributes) {
        String acteur = principal != null ? principal.getName() : "RESPONSABLE_STAGES";
        stageService.changerStatut(id, statut, acteur);
        redirectAttributes.addFlashAttribute("messageSucces", "Statut du stage mis à jour.");
        return "redirect:/stages/" + id;
    }
}