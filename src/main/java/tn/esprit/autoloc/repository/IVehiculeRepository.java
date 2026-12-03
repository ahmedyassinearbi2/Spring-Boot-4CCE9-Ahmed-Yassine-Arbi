package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.enums.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {


    List<Vehicule> findByMarque(String marque);                                   // 1
    List<Vehicule> findByMarqueContaining(String texte);                          // 5
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);            // 8
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);   // 11
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);  // 17

}