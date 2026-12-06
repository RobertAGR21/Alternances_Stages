package ga.inptic.stages.exception;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RegleMetierException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleRegleMetier(RegleMetierException ex, Model model) {
        model.addAttribute("titreErreur", "Règle de gestion non respectée");
        model.addAttribute("messageErreur", ex.getMessage());
        return "error/500";
    }

    @ExceptionHandler(RessourceIntrouvableException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleIntrouvable(RessourceIntrouvableException ex, Model model) {
        model.addAttribute("titreErreur", "Ressource introuvable");
        model.addAttribute("messageErreur", ex.getMessage());
        return "error/404";
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleGeneric(Exception ex, Model model) {
        model.addAttribute("titreErreur", "Erreur interne de l'application");
        model.addAttribute("messageErreur", "Une erreur inattendue s'est produite. Veuillez réessayer.");
        return "error/500";
    }
}