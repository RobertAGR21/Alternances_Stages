package ga.inptic.stages.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "candidatures")
public class Candidature {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "offre_id", nullable = false)
    private Offre offre;

    @ManyToOne(optional = false)
    @JoinColumn(name = "etudiant_id", nullable = false)
    private Etudiant etudiant;

    @Column(name = "date_candidature", nullable = false)
    private LocalDateTime dateCandidature = LocalDateTime.now();

    @Column(name = "cv_nom_fichier", nullable = false, length = 255)
    private String cvNomFichier;

    @Column(name = "cv_chemin", nullable = false, length = 500)
    private String cvChemin;

    @Column(name = "message_motivation", columnDefinition = "TEXT")
    private String messageMotivation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatutCandidature statut = StatutCandidature.EN_ATTENTE;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Offre getOffre() { return offre; }
    public void setOffre(Offre offre) { this.offre = offre; }
    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant etudiant) { this.etudiant = etudiant; }
    public LocalDateTime getDateCandidature() { return dateCandidature; }
    public void setDateCandidature(LocalDateTime dateCandidature) { this.dateCandidature = dateCandidature; }
    public String getCvNomFichier() { return cvNomFichier; }
    public void setCvNomFichier(String cvNomFichier) { this.cvNomFichier = cvNomFichier; }
    public String getCvChemin() { return cvChemin; }
    public void setCvChemin(String cvChemin) { this.cvChemin = cvChemin; }
    public String getMessageMotivation() { return messageMotivation; }
    public void setMessageMotivation(String messageMotivation) { this.messageMotivation = messageMotivation; }
    public StatutCandidature getStatut() { return statut; }
    public void setStatut(StatutCandidature statut) { this.statut = statut; }
}