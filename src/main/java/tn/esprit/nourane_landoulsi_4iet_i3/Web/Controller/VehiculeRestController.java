package tn.esprit.nourane_landoulsi_4iet_i3.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.Vehicule;
import tn.esprit.nourane_landoulsi_4iet_i3.services.IVehiculeService;

import java.util.List;

@Tag(name="Vehicule" , description="Gestion Vehicule")
@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;
    @Operation(summary = "AJOUTER Vehicule")
    @PostMapping
    public Vehicule createVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.createVehicule(vehicule);
    }

    @GetMapping
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.getAllVehicules();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicule> getVehiculeById(@PathVariable Long id) {
        Vehicule vehicule = vehiculeService.getVehiculeById(id);
        return vehicule != null ? ResponseEntity.ok(vehicule)
                : ResponseEntity.notFound().build();
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<Vehicule> getVehiculeByName(@PathVariable String name) {
        Vehicule vehicule = vehiculeService.getVehiculeByName(name);
        return vehicule != null ? ResponseEntity.ok(vehicule)
                : ResponseEntity.notFound().build();
    }

    @GetMapping("/search/{name}")
    public ResponseEntity<Vehicule> findVehiculeByName(@PathVariable String name) {
        Vehicule vehicule = vehiculeService.findVehiculeByName(name);
        return vehicule != null ? ResponseEntity.ok(vehicule)
                : ResponseEntity.notFound().build();
    }

    @PutMapping
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @DeleteMapping("/{id}")
    public void deleteVehiculeById(@PathVariable Long id) {
        vehiculeService.deleteVehiculeById(id);
    }

    @PutMapping("/{idVehicule}/agence/{idAgence}")
    public Vehicule assignVehiculeToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.assignVehiculeToAgence(idVehicule, idAgence);
    }

    @PutMapping("{idVehicule}/{idEquipement}")
    public Vehicule assignVehiculeToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return vehiculeService.assignVehiculeToEquipement(idVehicule,idEquipement);
    }
    @DeleteMapping("/{idVehicule}/agence/{idAgence}")
    public Vehicule unassignVehiculeToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.UnassignVehiculeToAgence(idVehicule, idAgence);
    }
    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule unassignVehiculeToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.UnassignVehiculeToEquipement(idVehicule, idEquipement);
    }
    @PostMapping("/{idAgence}")
    public Vehicule AddVehiculeAndaAssignedToAgences(@RequestBody Vehicule vehicule, @PathVariable long idAgence) {
        return vehiculeService.AddVehiculeAndaAssignedToAgences(vehicule, idAgence);
    }


    }