package ga.inptic.stages.controller;

import ga.inptic.stages.dto.InscriptionDto;
import ga.inptic.stages.entity.Role;
import ga.inptic.stages.service.UtilisateurService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class InscriptionController {

    private final UtilisateurService utilisateurService;

    public InscriptionController(UtilisateurService utilisateurService) {
        this.utilisateurService = utilisateurService;
    }

    @GetMapping("/register")
    public String afficherFormulaire(Model model) {
        model.addAttribute("inscriptionForm", new InscriptionDto());
        model.addAttribute("roles", Role.values());
        return "register";
    }

    @PostMapping("/register")
    public String traiterInscription(@Valid @ModelAttribute("inscriptionForm") InscriptionDto form,
                                     BindingResult bindingResult,
                                     RedirectAttributes redirectAttributes,
                                     Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("roles", Role.values());
            return "register";
        }

        utilisateurService.inscrire(form);
        redirectAttributes.addFlashAttribute("messageSucces", "Compte créé avec succès. Vous pouvez maintenant vous connecter.");
        return "redirect:/login";
    }
}