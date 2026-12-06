package ga.inptic.stages.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "journaux_stage")
public class JournalStage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "stage_id", nullable = false)
    private Stage stage;

    @Column(name = "semaine_numero", nullable = false)
    private Integer semaineNumero;

    @Column(name = "date_debut_semaine", nullable = false)
    private LocalDate dateDebutSemaine;

    @Column(name = "resume_activites", nullable = false, columnDefinition = "TEXT")
    private String resumeActivites;

    @Column(name = "competences_acquises", columnDefinition = "TEXT")
    private String competencesAcquises;

    @Column(columnDefinition = "TEXT")
    private String difficultes;

    @Column(name = "date_saisie", nullable = false)
    private LocalDateTime dateSaisie = LocalDateTime.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Stage getStage() { return stage; }
    public void setStage(Stage stage) { this.stage = stage; }
    public Integer getSemaineNumero() { return semaineNumero; }
    public void setSemaineNumero(Integer semaineNumero) { this.semaineNumero = semaineNumero; }
    public LocalDate getDateDebutSemaine() { return dateDebutSemaine; }
    public void setDateDebutSemaine(LocalDate dateDebutSemaine) { this.dateDebutSemaine = dateDebutSemaine; }
    public String getResumeActivites() { return resumeActivites; }
    public void setResumeActivites(String resumeActivites) { this.resumeActivites = resumeActivites; }
    public String getCompetencesAcquises() { return competencesAcquises; }
    public void setCompetencesAcquises(String competencesAcquises) { this.competencesAcquises = competencesAcquises; }
    public String getDifficultes() { return difficultes; }
    public void setDifficultes(String difficultes) { this.difficultes = difficultes; }
    public LocalDateTime getDateSaisie() { return dateSaisie; }
    public void setDateSaisie(LocalDateTime dateSaisie) { this.dateSaisie = dateSaisie; }
}