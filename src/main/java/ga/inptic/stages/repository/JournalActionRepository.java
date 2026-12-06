package ga.inptic.stages.repository;

import ga.inptic.stages.entity.JournalAction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JournalActionRepository extends JpaRepository<JournalAction, Long> {
    List<JournalAction> findTop20ByOrderByDateActionDesc();
}