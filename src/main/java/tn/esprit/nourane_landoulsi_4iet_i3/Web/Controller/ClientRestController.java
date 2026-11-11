package tn.esprit.nourane_landoulsi_4iet_i3.Web.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.Client;
import tn.esprit.nourane_landoulsi_4iet_i3.services.IClientService;

import java.util.List;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientRestController {

    private final IClientService service;

    @PostMapping
    public Client createClient(@RequestBody Client obj) {
        return service.createClient(obj);
    }

    @GetMapping
    public List<Client> getAllClients() {
        return service.getAllClients();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Client> getClientById(@PathVariable Long id) {
        Client obj = service.getClientById(id);
        return obj != null ? ResponseEntity.ok(obj) : ResponseEntity.notFound().build();
    }

    @PutMapping
    public Client updateClient(@RequestBody Client obj) {
        return service.updateClient(obj);
    }

    @DeleteMapping("/{id}")
    public void deleteClientById(@PathVariable Long id) {
        service.deleteClientById(id);
    }
}
