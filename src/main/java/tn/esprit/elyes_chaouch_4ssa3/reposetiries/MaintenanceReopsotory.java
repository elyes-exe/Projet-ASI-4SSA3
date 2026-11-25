package tn.esprit.elyes_chaouch_4ssa3.reposetiries;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.elyes_chaouch_4ssa3.entities.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface MaintenanceReopsotory extends  JpaRepository<Maintenance, Long>{
    List<Maintenance> findByDateFinBetween(LocalDate dateDebut, LocalDate dateFin);
}
