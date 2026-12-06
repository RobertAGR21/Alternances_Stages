package ga.inptic.stages.repository;

import ga.inptic.stages.entity.Encadreur;
import ga.inptic.stages.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EncadreurRepository extends JpaRepository<Encadreur, Long> {
    Optional<Encadreur> findByUtilisateur(Utilisateur utilisateur);
}