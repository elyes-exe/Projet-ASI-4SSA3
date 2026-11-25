package tn.esprit.elyes_chaouch_4ssa3.reposetiries;
import org.springframework.data.jpa.repository.JpaRepository;
import  tn.esprit.elyes_chaouch_4ssa3.entities.Agence;

import java.util.List;

public interface AgenceReposotirie extends JpaRepository<Agence, Long>{
    List<Agence> findByVille(String ville);
    List<Agence> findByNomEndingWithIgnoreCase(String suffixe);
}
