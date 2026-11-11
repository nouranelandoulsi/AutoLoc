package tn.esprit.nourane_landoulsi_4iet_i3.Web.Controller;



import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.Reservation;
import tn.esprit.nourane_landoulsi_4iet_i3.services.IReservationService;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationRestController {

    private final IReservationService service;

    @PostMapping
    public Reservation createReservation(@RequestBody Reservation obj) {
        return service.createReservation(obj);
    }

    @GetMapping
    public List<Reservation> getAllReservations() {
        return service.getAllReservations();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getReservationById(@PathVariable Long id) {
        Reservation obj = service.getReservationById(id);
        return obj != null ? ResponseEntity.ok(obj) : ResponseEntity.notFound().build();
    }

    @PutMapping
    public Reservation updateReservation(@RequestBody Reservation obj) {
        return service.updateReservation(obj);
    }

    @DeleteMapping("/{id}")
    public void deleteReservationById(@PathVariable Long id) {
        service.deleteReservationById(id);
    }
}
