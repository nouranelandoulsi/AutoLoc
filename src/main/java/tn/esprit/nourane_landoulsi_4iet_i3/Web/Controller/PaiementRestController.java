package tn.esprit.nourane_landoulsi_4iet_i3.Web.Controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.Paiement;
import tn.esprit.nourane_landoulsi_4iet_i3.services.IPaiementService;

import java.util.List;

@RestController
@RequestMapping("/paiements")
@RequiredArgsConstructor
public class PaiementRestController {

    private final IPaiementService service;

    @PostMapping
    public Paiement createPaiement(@RequestBody Paiement obj) {
        return service.createPaiement(obj);
    }

    @GetMapping
    public List<Paiement> getAllPaiements() {
        return service.getAllPaiements();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paiement> getPaiementById(@PathVariable Long id) {
        Paiement obj = service.getPaiementById(id);
        return obj != null ? ResponseEntity.ok(obj) : ResponseEntity.notFound().build();
    }

    @PutMapping
    public Paiement updatePaiement(@RequestBody Paiement obj) {
        return service.updatePaiement(obj);
    }

    @DeleteMapping("/{id}")
    public void deletePaiementById(@PathVariable Long id) {
        service.deletePaiementById(id);
    }
}

