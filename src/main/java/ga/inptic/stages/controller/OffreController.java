package ga.inptic.stages.controller;

import ga.inptic.stages.dto.OffreFormDto;
import ga.inptic.stages.entity.Offre;
import ga.inptic.stages.service.OffreService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/offres")
public class OffreController {

    private final OffreService offreService;

    public OffreController(OffreService offreService) {
        this.offreService = offreService;
    }

    @GetMapping
    public String listerOffres(@RequestParam(required = false) String domaine,
                               @RequestParam(required = false) Integer duree,
                               @RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "6") int size,
                               @RequestParam(defaultValue = "datePublication") String sortBy,
                               Model model) {
        Page<Offre> pageOffres = offreService.rechercherOffres(domaine, duree, page, size, sortBy);
        model.addAttribute("pageOffres", pageOffres);
        model.addAttribute("domaine", domaine);
        model.addAttribute("duree", duree);
        model.addAttribute("sortBy", sortBy);
        return "offres/liste";
    }

    @GetMapping("/{id}")
    public String detailOffre(@PathVariable Long id, Model model) {
        Offre offre = offreService.trouverParId(id);
        model.addAttribute("offre", offre);
        model.addAttribute("expiree", offreService.estExpiree(offre));
        return "offres/detail";
    }

    @GetMapping("/nouvelle")
    public String formulaireNouvelleOffre(Model model) {
        model.addAttribute("offreForm", new OffreFormDto());
        model.addAttribute("modeEdition", false);
        return "offres/formulaire";
    }

    @PostMapping("/nouvelle")
    public String creerOffre(@Valid @ModelAttribute("offreForm") OffreFormDto form,
                             BindingResult bindingResult,
                             @RequestParam(defaultValue = "1") Long entrepriseId,
                             Principal principal,
                             RedirectAttributes redirectAttributes,
                             Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("modeEdition", false);
            return "offres/formulaire";
        }
        String acteur = principal != null ? principal.getName() : "ENTREPRISE";
        offreService.creerOffre(form, entrepriseId, acteur);
        redirectAttributes.addFlashAttribute("messageSucces", "L'offre de stage a bien été publiée.");
        return "redirect:/offres";
    }

    @GetMapping("/{id}/modifier")
    public String formulaireModification(@PathVariable Long id, Model model) {
        Offre offre = offreService.trouverParId(id);
        OffreFormDto form = new OffreFormDto();
        form.setId(offre.getId());
        form.setTitre(offre.getTitre());
        form.setDescription(offre.getDescription());
        form.setDomaine(offre.getDomaine());
        form.setDureeSemaines(offre.getDureeSemaines());
        form.setDateExpiration(offre.getDateExpiration());

        model.addAttribute("offreForm", form);
        model.addAttribute("modeEdition", true);
        return "offres/formulaire";
    }

    @PostMapping("/{id}/modifier")
    public String modifierOffre(@PathVariable Long id,
                              @Valid @ModelAttribute("offreForm") OffreFormDto form,
                              BindingResult bindingResult,
                              Principal principal,
                              RedirectAttributes redirectAttributes,
                              Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("modeEdition", true);
            return "offres/formulaire";
        }
        String acteur = principal != null ? principal.getName() : "ENTREPRISE";
        offreService.modifierOffre(id, form, acteur);
        redirectAttributes.addFlashAttribute("messageSucces", "L'offre a été mise à jour.");
        return "redirect:/offres/" + id;
    }

    @PostMapping("/{id}/supprimer")
    public String supprimerOffre(@PathVariable Long id,
                               Principal principal,
                               RedirectAttributes redirectAttributes) {
        String acteur = principal != null ? principal.getName() : "RESPONSABLE_STAGES";
        offreService.supprimerOffre(id, acteur);
        redirectAttributes.addFlashAttribute("messageSucces", "L'offre a été supprimée.");
        return "redirect:/offres";
    }
}