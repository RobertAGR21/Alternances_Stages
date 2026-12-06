package ga.inptic.stages.dto;

import ga.inptic.stages.entity.TypeEvaluateur;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class EvaluationFormDto {

    @NotNull(message = "Le stage est obligatoire.")
    private Long stageId;

    @NotNull(message = "Le type d'évaluateur est obligatoire.")
    private TypeEvaluateur typeEvaluateur;

    @NotNull(message = "La note technique est obligatoire.")
    @DecimalMin(value = "0.0", message = "La note technique doit être au minimum 0.")
    @DecimalMax(value = "20.0", message = "La note technique ne peut pas dépasser 20.")
    private BigDecimal noteTechnique;

    @NotNull(message = "La note de comportement est obligatoire.")
    @DecimalMin(value = "0.0", message = "La note de comportement doit être au minimum 0.")
    @DecimalMax(value = "20.0", message = "La note de comportement ne peut pas dépasser 20.")
    private BigDecimal noteComportement;

    @NotBlank(message = "Le commentaire d'évaluation est obligatoire.")
    private String commentaire;

    public Long getStageId() { return stageId; }
    public void setStageId(Long stageId) { this.stageId = stageId; }
    public TypeEvaluateur getTypeEvaluateur() { return typeEvaluateur; }
    public void setTypeEvaluateur(TypeEvaluateur typeEvaluateur) { this.typeEvaluateur = typeEvaluateur; }
    public BigDecimal getNoteTechnique() { return noteTechnique; }
    public void setNoteTechnique(BigDecimal noteTechnique) { this.noteTechnique = noteTechnique; }
    public BigDecimal getNoteComportement() { return noteComportement; }
    public void setNoteComportement(BigDecimal noteComportement) { this.noteComportement = noteComportement; }
    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }
}