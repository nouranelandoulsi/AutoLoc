package tn.esprit.nourane_landoulsi_4iet_i3.Web.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.Maintenance;
import tn.esprit.nourane_landoulsi_4iet_i3.services.IMaintenanceService;

import java.util.List;

@RestController
@RequestMapping("/maintenances")
@RequiredArgsConstructor
public class MaintenanceRestController {

    private final IMaintenanceService service;

    @PostMapping
    public Maintenance createMaintenance(@RequestBody Maintenance obj) {
        return service.createMaintenance(obj);
    }

    @GetMapping
    public List<Maintenance> getAllMaintenances() {
        return service.getAllMaintenances();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Maintenance> getMaintenanceById(@PathVariable Long id) {
        Maintenance obj = service.getMaintenanceById(id);
        return obj != null ? ResponseEntity.ok(obj) : ResponseEntity.notFound().build();
    }

    @PutMapping
    public Maintenance updateMaintenance(@RequestBody Maintenance obj) {
        return service.updateMaintenance(obj);
    }

    @DeleteMapping("/{id}")
    public void deleteMaintenanceById(@PathVariable Long id) {
        service.deleteMaintenanceById(id);
    }
}

