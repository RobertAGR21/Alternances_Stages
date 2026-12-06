package ga.inptic.stages.service;

import ga.inptic.stages.entity.JournalAction;
import ga.inptic.stages.repository.JournalActionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class JournalActionService {

    private final JournalActionRepository journalActionRepository;

    public JournalActionService(JournalActionRepository journalActionRepository) {
        this.journalActionRepository = journalActionRepository;
    }

    @Transactional
    public void enregistrerAction(String acteur, String action, String details) {
        JournalAction journal = new JournalAction();
        journal.setActeur(acteur != null && !acteur.isBlank() ? acteur : "SYSTEME");
        journal.setAction(action);
        journal.setDetails(details);
        journalActionRepository.save(journal);
    }

    @Transactional(readOnly = true)
    public List<JournalAction> dernieresActions() {
        return journalActionRepository.findTop20ByOrderByDateActionDesc();
    }
}