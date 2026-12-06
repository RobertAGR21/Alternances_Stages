package ga.inptic.stages.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class OffreFormDto {

    private Long id;

    @NotBlank(message = "Le titre de l'offre est obligatoire.")
    @Size(max = 180, message = "Le titre ne doit pas dépasser 180 caractères.")
    private String titre;

    @NotBlank(message = "La description est obligatoire.")
    private String description;

    @NotBlank(message = "Le domaine est obligatoire.")
    private String domaine;

    @NotNull(message = "La durée en semaines est obligatoire.")
    @Min(value = 1, message = "La durée doit être d'au moins 1 semaine.")
    @Max(value = 52, message = "La durée ne peut pas dépasser 52 semaines.")
    private Integer dureeSemaines;

    @NotNull(message = "La date d'expiration est obligatoire.")
    @FutureOrPresent(message = "La date d'expiration doit être aujourd'hui ou dans le futur.")
    private LocalDate dateExpiration;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getDomaine() { return domaine; }
    public void setDomaine(String domaine) { this.domaine = domaine; }
    public Integer getDureeSemaines() { return dureeSemaines; }
    public void setDureeSemaines(Integer dureeSemaines) { this.dureeSemaines = dureeSemaines; }
    public LocalDate getDateExpiration() { return dateExpiration; }
    public void setDateExpiration(LocalDate dateExpiration) { this.dateExpiration = dateExpiration; }
}