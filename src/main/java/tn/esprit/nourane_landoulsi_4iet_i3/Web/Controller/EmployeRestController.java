package tn.esprit.nourane_landoulsi_4iet_i3.Web.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.Employe;
import tn.esprit.nourane_landoulsi_4iet_i3.services.IEmployeService;

import java.util.List;

@RestController
@RequestMapping("/employes")
@RequiredArgsConstructor
public class EmployeRestController {

    private final IEmployeService service;

    @PostMapping
    public Employe createEmploye(@RequestBody Employe obj) {
        return service.createEmploye(obj);
    }

    @GetMapping
    public List<Employe> getAllEmployes() {
        return service.getAllEmployes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employe> getEmployeById(@PathVariable Long id) {
        Employe obj = service.getEmployeById(id);
        return obj != null ? ResponseEntity.ok(obj) : ResponseEntity.notFound().build();
    }

    @PutMapping
    public Employe updateEmploye(@RequestBody Employe obj) {
        return service.updateEmploye(obj);
    }

    @DeleteMapping("/{id}")
    public void deleteEmployeById(@PathVariable Long id) {
        service.deleteEmployeById(id);
    }
}
