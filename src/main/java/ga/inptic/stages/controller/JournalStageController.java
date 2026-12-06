package ga.inptic.stages.controller;

import ga.inptic.stages.dto.JournalStageFormDto;
import ga.inptic.stages.service.JournalStageService;
import ga.inptic.stages.service.StageService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/stages/{stageId}/journal")
public class JournalStageController {

    private final JournalStageService journalStageService;
    private final StageService stageService;

    public JournalStageController(JournalStageService journalStageService,
                                  StageService stageService) {
        this.journalStageService = journalStageService;
        this.stageService = stageService;
    }

    @GetMapping
    public String afficherJournal(@PathVariable Long stageId, Model model) {
        JournalStageFormDto form = new JournalStageFormDto();
        form.setStageId(stageId);

        model.addAttribute("stage", stageService.trouverParId(stageId));
        model.addAttribute("entrees", journalStageService.listerParStage(stageId));
        model.addAttribute("journalForm", form);
        return "stages/journal";
    }

    @PostMapping
    public String ajouterEntree(@PathVariable Long stageId,
                                @Valid @ModelAttribute("journalForm") JournalStageFormDto form,
                                BindingResult bindingResult,
                                Principal principal,
                                RedirectAttributes redirectAttributes,
                                Model model) {
        form.setStageId(stageId);
        if (bindingResult.hasErrors()) {
            model.addAttribute("stage", stageService.trouverParId(stageId));
            model.addAttribute("entrees", journalStageService.listerParStage(stageId));
            return "stages/journal";
        }
        String acteur = principal != null ? principal.getName() : "ETUDIANT";
        journalStageService.ajouterEntree(form, acteur);
        redirectAttributes.addFlashAttribute("messageSucces", "Entrée hebdomadaire ajoutée au journal.");
        return "redirect:/stages/" + stageId + "/journal";
    }
}