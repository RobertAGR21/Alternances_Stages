package ga.inptic.stages.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "evaluations")
public class Evaluation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "stage_id", nullable = false)
    private Stage stage;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_evaluateur", nullable = false, length = 30)
    private TypeEvaluateur typeEvaluateur;

    @Column(name = "note_technique", nullable = false, precision = 4, scale = 2)
    private BigDecimal noteTechnique;

    @Column(name = "note_comportement", nullable = false, precision = 4, scale = 2)
    private BigDecimal noteComportement;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String commentaire;

    @Column(name = "date_evaluation", nullable = false)
    private LocalDateTime dateEvaluation = LocalDateTime.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Stage getStage() { return stage; }
    public void setStage(Stage stage) { this.stage = stage; }
    public TypeEvaluateur getTypeEvaluateur() { return typeEvaluateur; }
    public void setTypeEvaluateur(TypeEvaluateur typeEvaluateur) { this.typeEvaluateur = typeEvaluateur; }
    public BigDecimal getNoteTechnique() { return noteTechnique; }
    public void setNoteTechnique(BigDecimal noteTechnique) { this.noteTechnique = noteTechnique; }
    public BigDecimal getNoteComportement() { return noteComportement; }
    public void setNoteComportement(BigDecimal noteComportement) { this.noteComportement = noteComportement; }
    public String getCommentaire() { return commentaire; }
    public void setCommentaire(String commentaire) { this.commentaire = commentaire; }
    public LocalDateTime getDateEvaluation() { return dateEvaluation; }
    public void setDateEvaluation(LocalDateTime dateEvaluation) { this.dateEvaluation = dateEvaluation; }
}