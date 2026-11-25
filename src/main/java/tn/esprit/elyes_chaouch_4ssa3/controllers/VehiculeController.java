package tn.esprit.elyes_chaouch_4ssa3.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.elyes_chaouch_4ssa3.entities.CategorieVehicule;
import tn.esprit.elyes_chaouch_4ssa3.entities.Vehicule;
import tn.esprit.elyes_chaouch_4ssa3.services.interfaces.IVehiculeService;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/vehicule")
public class VehiculeController {
    IVehiculeService vehiculeService;

    @PostMapping("/ajouter")
    public Vehicule ajouterVehicule(@RequestBody Vehicule a) {
        return vehiculeService.ajouterVehicule(a);
    }

    @PutMapping("/modifier")
    public Vehicule updateVehicule(@RequestBody Vehicule a) {
        return vehiculeService.updateVehicule(a);
    }

    @DeleteMapping("/supprimer/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }

    @GetMapping("/get/{id}")
    public Vehicule getVehicule(@PathVariable Long id) {
        return vehiculeService.getVehicule(id);
    }

    @GetMapping("/getAll")
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.getAllVehicules();
    }

    @PutMapping("/affecter/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    @PutMapping("/affecter-equipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecter-equipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    @GetMapping("/recherche/par-marque")
    public List<Vehicule> rechercherParMarque(@RequestParam("marque") String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    @GetMapping("/recherche/par-categorie")
    public List<Vehicule> rechercherParCategorie(@RequestParam("categorie") CategorieVehicule categorie) {
        return vehiculeService.rechercherParCategorie(categorie);
    }

    @GetMapping("/recherche/disponibles")
    public List<Vehicule> rechercherDisponibles() {
        return vehiculeService.rechercherDisponibles();
    }

    @GetMapping("/recherche/marque-contient")
    public List<Vehicule> rechercherMarqueContenant(@RequestParam("marque") String marque) {
        return vehiculeService.rechercherMarqueContenant(marque);
    }

    @GetMapping("/recherche/modele-commence-par")
    public List<Vehicule> rechercherModeleCommencantPar(@RequestParam("debutModele") String debutModele) {
        return vehiculeService.rechercherModeleCommencantPar(debutModele);
    }

    @GetMapping("/recherche/tarif-superieur-a-100")
    public List<Vehicule> rechercherTarifSuperieurA100() {
        return vehiculeService.rechercherTarifSuperieurA100();
    }

    @GetMapping("/recherche/tarif-inferieur-a-50")
    public List<Vehicule> rechercherTarifInferieurA50() {
        return vehiculeService.rechercherTarifInferieurA50();
    }

    @GetMapping("/recherche/tarif-superieur-ou-egal-a-80")
    public List<Vehicule> rechercherTarifSuperieurOuEgalA80() {
        return vehiculeService.rechercherTarifSuperieurOuEgalA80();
    }

    @GetMapping("/recherche/marque-disponible")
    public List<Vehicule> rechercherParMarqueEtDisponibles(@RequestParam("marque") String marque) {
        return vehiculeService.rechercherParMarqueEtDisponibles(marque);
    }

    @GetMapping("/recherche/suv-ou-berline")
    public List<Vehicule> rechercherSUVouBerline() {
        return vehiculeService.rechercherSUVouBerline();
    }

    @GetMapping("/recherche/marque-et-tarif-inferieur-a-100")
    public List<Vehicule> rechercherParMarqueEtTarifInferieurA100(@RequestParam("marque") String marque) {
        return vehiculeService.rechercherParMarqueEtTarifInferieurA100(marque);
    }

    @GetMapping("/recherche/disponibles/tarif-croissant")
    public List<Vehicule> rechercherDisponiblesParTarifCroissant() {
        return vehiculeService.rechercherDisponiblesParTarifCroissant();
    }

    @GetMapping("/recherche/tarif-decroissant")
    public List<Vehicule> rechercherParTarifDecroissant() {
        return vehiculeService.rechercherParTarifDecroissant();
    }
}
