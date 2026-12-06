package ga.inptic.stages.repository;

import ga.inptic.stages.entity.Entreprise;
import ga.inptic.stages.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EntrepriseRepository extends JpaRepository<Entreprise, Long> {
    Optional<Entreprise> findByUtilisateur(Utilisateur utilisateur);
}