package ga.inptic.stages.repository;

import ga.inptic.stages.entity.Etudiant;
import ga.inptic.stages.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    Optional<Etudiant> findByUtilisateur(Utilisateur utilisateur);
    Optional<Etudiant> findByMatricule(String matricule);
}