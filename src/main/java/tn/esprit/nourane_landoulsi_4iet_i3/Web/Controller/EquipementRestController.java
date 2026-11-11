package tn.esprit.nourane_landoulsi_4iet_i3.Web.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.Equipement;
import tn.esprit.nourane_landoulsi_4iet_i3.services.IEquipementService;

import java.util.List;

@RestController
@RequestMapping("/equipements")
@RequiredArgsConstructor
public class EquipementRestController {

    private final IEquipementService service;

    @PostMapping
    public Equipement createEquipement(@RequestBody Equipement obj) {
        return service.createEquipement(obj);
    }

    @GetMapping
    public List<Equipement> getAllEquipements() {
        return service.getAllEquipements();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Equipement> getEquipementById(@PathVariable Long id) {
        Equipement obj = service.getEquipementById(id);
        return obj != null ? ResponseEntity.ok(obj) : ResponseEntity.notFound().build();
    }

    @PutMapping
    public Equipement updateEquipement(@RequestBody Equipement obj) {
        return service.updateEquipement(obj);
    }

    @DeleteMapping("/{id}")
    public void deleteEquipementById(@PathVariable Long id) {
        service.deleteEquipementById(id);
    }
}
