package ga.inptic.stages.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class AffectationStageDto {

    @NotNull(message = "La candidature retenue est obligatoire.")
    private Long candidatureId;

    @NotNull(message = "L'encadreur académique est obligatoire.")
    private Long encadreurId;

    @NotBlank(message = "Le sujet du stage est obligatoire.")
    private String sujet;

    @NotNull(message = "La date de début est obligatoire.")
    private LocalDate dateDebut;

    @NotNull(message = "La date de fin est obligatoire.")
    private LocalDate dateFin;

    public Long getCandidatureId() { return candidatureId; }
    public void setCandidatureId(Long candidatureId) { this.candidatureId = candidatureId; }
    public Long getEncadreurId() { return encadreurId; }
    public void setEncadreurId(Long encadreurId) { this.encadreurId = encadreurId; }
    public String getSujet() { return sujet; }
    public void setSujet(String sujet) { this.sujet = sujet; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
}