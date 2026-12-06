package ga.inptic.stages.controller;

import ga.inptic.stages.dto.EvaluationFormDto;
import ga.inptic.stages.entity.TypeEvaluateur;
import ga.inptic.stages.service.EvaluationService;
import ga.inptic.stages.service.StageService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/stages/{stageId}/evaluations")
public class EvaluationController {

    private final EvaluationService evaluationService;
    private final StageService stageService;

    public EvaluationController(EvaluationService evaluationService,
                                StageService stageService) {
        this.evaluationService = evaluationService;
        this.stageService = stageService;
    }

    @GetMapping
    public String afficherEvaluations(@PathVariable Long stageId, Model model) {
        EvaluationFormDto form = new EvaluationFormDto();
        form.setStageId(stageId);

        model.addAttribute("stage", stageService.trouverParId(stageId));
        model.addAttribute("evaluations", evaluationService.listerParStage(stageId));
        model.addAttribute("typesEvaluateurs", TypeEvaluateur.values());
        model.addAttribute("evaluationForm", form);
        return "stages/evaluations";
    }

    @PostMapping
    public String enregistrerEvaluation(@PathVariable Long stageId,
                                      @Valid @ModelAttribute("evaluationForm") EvaluationFormDto form,
                                      BindingResult bindingResult,
                                      Principal principal,
                                      RedirectAttributes redirectAttributes,
                                      Model model) {
        form.setStageId(stageId);
        if (bindingResult.hasErrors()) {
            model.addAttribute("stage", stageService.trouverParId(stageId));
            model.addAttribute("evaluations", evaluationService.listerParStage(stageId));
            model.addAttribute("typesEvaluateurs", TypeEvaluateur.values());
            return "stages/evaluations";
        }
        String acteur = principal != null ? principal.getName() : "ENCADREUR";
        evaluationService.enregistrerEvaluation(form, acteur);
        redirectAttributes.addFlashAttribute("messageSucces", "Évaluation enregistrée avec succès.");
        return "redirect:/stages/" + stageId + "/evaluations";
    }
}