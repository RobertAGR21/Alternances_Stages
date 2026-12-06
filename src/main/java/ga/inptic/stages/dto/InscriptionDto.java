package ga.inptic.stages.dto;

import ga.inptic.stages.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class InscriptionDto {

    @NotBlank(message = "Le nom complet est obligatoire.")
    private String nomComplet;

    @NotBlank(message = "L'identifiant (username) est obligatoire.")
    @Size(min = 3, max = 100, message = "L'identifiant doit contenir entre 3 et 100 caractères.")
    private String username;

    @NotBlank(message = "L'adresse email est obligatoire.")
    @Email(message = "Veuillez saisir une adresse email valide.")
    private String email;

    private String telephone;

    @NotBlank(message = "Le mot de passe est obligatoire.")
    @Size(min = 6, message = "Le mot de passe doit contenir au moins 6 caractères.")
    private String password;

    @NotBlank(message = "Veuillez confirmer le mot de passe.")
    private String confirmationPassword;

    @NotNull(message = "Veuillez choisir un rôle.")
    private Role role = Role.ETUDIANT;

    // Étudiant
    private String matricule;
    private String filiere;
    private String niveau;

    // Entreprise
    private String nomEntreprise;
    private String secteurActivite;
    private String adresse;

    public String getNomComplet() { return nomComplet; }
    public void setNomComplet(String nomComplet) { this.nomComplet = nomComplet; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getConfirmationPassword() { return confirmationPassword; }
    public void setConfirmationPassword(String confirmationPassword) { this.confirmationPassword = confirmationPassword; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }

    public String getFiliere() { return filiere; }
    public void setFiliere(String filiere) { this.filiere = filiere; }

    public String getNiveau() { return niveau; }
    public void setNiveau(String niveau) { this.niveau = niveau; }

    public String getNomEntreprise() { return nomEntreprise; }
    public void setNomEntreprise(String nomEntreprise) { this.nomEntreprise = nomEntreprise; }

    public String getSecteurActivite() { return secteurActivite; }
    public void setSecteurActivite(String secteurActivite) { this.secteurActivite = secteurActivite; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
}