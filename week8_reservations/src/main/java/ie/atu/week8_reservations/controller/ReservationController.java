package ie.atu.week8_reservations.controller;

import ie.atu.week8_reservations.model.Reservation;
import ie.atu.week8_reservations.service.ReservationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    // Constructor injection
    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    // Creates a reservation
    @PostMapping
    public ResponseEntity<Reservation> createReservation(@Valid @RequestBody Reservation reservation) {
        Reservation created = reservationService.addReservation(reservation);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // Gets all reservations
    @GetMapping
    public ResponseEntity<List<Reservation>> getAllReservations() {
        List<Reservation> all = reservationService.getAllReservations();
        return ResponseEntity.ok(all);
    }

    //Gets reservation by ID
    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getReservationById(@PathVariable Long id) {
        Reservation found = reservationService.getReservationById(id);
        return ResponseEntity.ok(found);
    }
}