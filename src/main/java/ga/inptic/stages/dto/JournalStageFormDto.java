package ga.inptic.stages.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class JournalStageFormDto {

    @NotNull(message = "Le stage est obligatoire.")
    private Long stageId;

    @NotNull(message = "Le numéro de semaine est obligatoire.")
    @Min(value = 1, message = "Le numéro de semaine doit être supérieur ou égal à 1.")
    private Integer semaineNumero;

    @NotNull(message = "La date de début de semaine est obligatoire.")
    private LocalDate dateDebutSemaine;

    @NotBlank(message = "Le résumé des activités est obligatoire.")
    private String resumeActivites;

    private String competencesAcquises;
    private String difficultes;

    public Long getStageId() { return stageId; }
    public void setStageId(Long stageId) { this.stageId = stageId; }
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
}