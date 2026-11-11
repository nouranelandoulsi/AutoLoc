package tn.esprit.nourane_landoulsi_4iet_i3.Web.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.Contrat;
import tn.esprit.nourane_landoulsi_4iet_i3.services.IContratService;

import java.util.List;

@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
public class ContratRestController {

    private final IContratService service;

    @PostMapping
    public Contrat createContrat(@RequestBody Contrat obj) {
        return service.createContrat(obj);
    }

    @GetMapping
    public List<Contrat> getAllContrats() {
        return service.getAllContrats();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contrat> getContratById(@PathVariable Long id) {
        Contrat obj = service.getContratById(id);
        return obj != null ? ResponseEntity.ok(obj) : ResponseEntity.notFound().build();
    }

    @PutMapping
    public Contrat updateContrat(@RequestBody Contrat obj) {
        return service.updateContrat(obj);
    }

    @DeleteMapping("/{id}")
    public void deleteContratById(@PathVariable Long id) {
        service.deleteContratById(id);
    }
}
