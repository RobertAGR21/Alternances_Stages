package ga.inptic.stages.controller;

import ga.inptic.stages.service.DashboardService;
import ga.inptic.stages.service.JournalActionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthDashboardController {

    private final DashboardService dashboardService;
    private final JournalActionService journalActionService;

    public AuthDashboardController(DashboardService dashboardService,
                                   JournalActionService journalActionService) {
        this.dashboardService = dashboardService;
        this.journalActionService = journalActionService;
    }

    @GetMapping("/")
    public String accueil() {
        return "redirect:/dashboard";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("stats", dashboardService.obtenirIndicateurs());
        model.addAttribute("dernieresActions", journalActionService.dernieresActions());
        return "dashboard";
    }
}