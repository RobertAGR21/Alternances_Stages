package ga.inptic.stages.service;

import ga.inptic.stages.dto.InscriptionDto;
import ga.inptic.stages.entity.Entreprise;
import ga.inptic.stages.entity.Etudiant;
import ga.inptic.stages.entity.Role;
import ga.inptic.stages.entity.Utilisateur;
import ga.inptic.stages.exception.RegleMetierException;
import ga.inptic.stages.repository.EntrepriseRepository;
import ga.inptic.stages.repository.EtudiantRepository;
import ga.inptic.stages.repository.UtilisateurRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final EtudiantRepository etudiantRepository;
    private final EntrepriseRepository entrepriseRepository;
    private final PasswordEncoder passwordEncoder;
    private final JournalActionService journalActionService;

    public UtilisateurService(UtilisateurRepository utilisateurRepository,
                              EtudiantRepository etudiantRepository,
                              EntrepriseRepository entrepriseRepository,
                              PasswordEncoder passwordEncoder,
                              JournalActionService journalActionService) {
        this.utilisateurRepository = utilisateurRepository;
        this.etudiantRepository = etudiantRepository;
        this.entrepriseRepository = entrepriseRepository;
        this.passwordEncoder = passwordEncoder;
        this.journalActionService = journalActionService;
    }

    @Transactional
    public Utilisateur inscrire(InscriptionDto dto) {
        String usernameNettoye = dto.getUsername().trim();

        if (!dto.getPassword().equals(dto.getConfirmationPassword())) {
            throw new RegleMetierException("La confirmation du mot de passe ne correspond pas.");
        }

        if (utilisateurRepository.findByUsername(usernameNettoye).isPresent()) {
            throw new RegleMetierException("Cet identifiant est déjà utilisé.");
        }

        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setUsername(usernameNettoye);
        utilisateur.setPassword(passwordEncoder.encode(dto.getPassword()));
        utilisateur.setRole(dto.getRole());
        utilisateur.setActif(true);

        Utilisateur sauvegarde = utilisateurRepository.save(utilisateur);

        String[] partiesNom = decouperNomComplet(dto.getNomComplet());
        String nom = partiesNom[0];
        String prenom = partiesNom[1];

        if (dto.getRole() == Role.ETUDIANT) {
            Etudiant etudiant = new Etudiant();
            etudiant.setUtilisateur(sauvegarde);
            etudiant.setNom(nom);
            etudiant.setPrenom(prenom);
            etudiant.setEmail(dto.getEmail().trim());
            etudiant.setTelephone(dto.getTelephone() != null ? dto.getTelephone().trim() : null);

            String mat = (dto.getMatricule() != null && !dto.getMatricule().isBlank())
                    ? dto.getMatricule().trim()
                    : "ETU-" + sauvegarde.getId();
            etudiant.setMatricule(mat);

            etudiant.setFiliere(
                    (dto.getFiliere() != null && !dto.getFiliere().isBlank())
                            ? dto.getFiliere().trim()
                            : "Non renseignée"
            );
            etudiant.setNiveau(
                    (dto.getNiveau() != null && !dto.getNiveau().isBlank())
                            ? dto.getNiveau().trim()
                            : "Licence 2"
            );

            etudiantRepository.save(etudiant);

        } else if (dto.getRole() == Role.ENTREPRISE) {
            Entreprise entreprise = new Entreprise();
            entreprise.setUtilisateur(sauvegarde);

            String nomEntreprise = (dto.getNomEntreprise() != null && !dto.getNomEntreprise().isBlank())
                    ? dto.getNomEntreprise().trim()
                    : dto.getNomComplet().trim();
            entreprise.setNom(nomEntreprise);

            entreprise.setSecteurActivite(
                    (dto.getSecteurActivite() != null && !dto.getSecteurActivite().isBlank())
                            ? dto.getSecteurActivite().trim()
                            : "Non renseigné"
            );
            entreprise.setAdresse(
                    (dto.getAdresse() != null && !dto.getAdresse().isBlank())
                            ? dto.getAdresse().trim()
                            : "Non renseignée"
            );
            entreprise.setContactEmail(dto.getEmail().trim());
            entreprise.setTelephone(
                    (dto.getTelephone() != null && !dto.getTelephone().isBlank())
                            ? dto.getTelephone().trim()
                            : "Non renseigné"
            );

            entrepriseRepository.save(entreprise);
        }

        journalActionService.enregistrerAction(
                sauvegarde.getUsername(),
                "INSCRIPTION",
                "Nouveau compte créé (" + sauvegarde.getRole() + ")"
        );

        return sauvegarde;
    }

    /** Découpe "Prénom Nom" ou "Nom Complet" en [nom, prenom]. */
    private String[] decouperNomComplet(String nomComplet) {
        String nettoye = nomComplet.trim().replaceAll("\\s+", " ");
        int espace = nettoye.indexOf(' ');
        if (espace > 0) {
            return new String[]{
                    nettoye.substring(espace + 1).trim(),
                    nettoye.substring(0, espace).trim()
            };
        }
        return new String[]{nettoye, nettoye};
    }
}