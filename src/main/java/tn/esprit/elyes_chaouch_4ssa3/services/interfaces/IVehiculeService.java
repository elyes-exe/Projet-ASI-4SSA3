package tn.esprit.elyes_chaouch_4ssa3.services.interfaces;

import tn.esprit.elyes_chaouch_4ssa3.entities.Vehicule;
import tn.esprit.elyes_chaouch_4ssa3.entities.CategorieVehicule;
import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule a);
    Vehicule updateVehicule(Vehicule a);
    void deleteVehicule(Long id);
    Vehicule getVehicule(Long id);
    List<Vehicule> getAllVehicules();
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> rechercherParMarque(String marque);
    List<Vehicule> rechercherParCategorie(CategorieVehicule categorie);
    List<Vehicule> rechercherDisponibles();
    List<Vehicule> rechercherMarqueContenant(String marque);
    List<Vehicule> rechercherModeleCommencantPar(String debutModele);
    List<Vehicule> rechercherTarifSuperieurA100();
    List<Vehicule> rechercherTarifInferieurA50();
    List<Vehicule> rechercherTarifSuperieurOuEgalA80();
    List<Vehicule> rechercherParMarqueEtDisponibles(String marque);
    List<Vehicule> rechercherSUVouBerline();
    List<Vehicule> rechercherParMarqueEtTarifInferieurA100(String marque);
    List<Vehicule> rechercherDisponiblesParTarifCroissant();
    List<Vehicule> rechercherParTarifDecroissant();
}
