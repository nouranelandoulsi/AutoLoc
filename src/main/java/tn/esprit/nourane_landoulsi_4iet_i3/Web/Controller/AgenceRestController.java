package tn.esprit.nourane_landoulsi_4iet_i3.Web.Controller;import org.springframework.http.ResponseEntity;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.Agence;
import tn.esprit.nourane_landoulsi_4iet_i3.services.IAgenceService;

import java.util.List;

@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
public class AgenceRestController {

    private final IAgenceService service;

    @PostMapping
    public Agence createAgence(@RequestBody Agence obj) {
        return service.createAgence(obj);
    }

    @GetMapping
    public List<Agence> getAllAgences() {
        return service.getAllAgences();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Agence> getAgenceById(@PathVariable Long id) {
        Agence obj = service.getAgenceById(id);
        return obj != null ? ResponseEntity.ok(obj) : ResponseEntity.notFound().build();
    }

    @PutMapping
    public Agence updateAgence(@RequestBody Agence obj) {
        return service.updateAgence(obj);
    }

    @DeleteMapping("/{id}")
    public void deleteAgenceById(@PathVariable Long id) {
        service.deleteAgenceById(id);
    }
}
