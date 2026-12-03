package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationResponseDto;
import tn.esprit.autoloc.service.IReservationService;

@Tag(name = "Gestion Reservation", description = "CRUD des réservations")
@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final IReservationService reservationService;


    // http://localhost:8081/api/reservations/1
    @Operation(summary = "Récupérer une réservation",
            description = "Récupérer une réservation à partir de son identifiant")
    @GetMapping("/{id}")
    public Reservation getById(@PathVariable Long id) {
        return reservationService.findById(id);
    }

    @Operation(summary = "Ajouter une réservation",
            description = "Créer une réservation dans la base de données")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Reservation create(@RequestBody Reservation reservation) {
        return reservationService.create(reservation);
    }

    @Operation(summary = "Modifier une réservation",
            description = "Mettre à jour une réservation existant(e) à partir de son identifiant")
    @PutMapping("/{id}")
    public Reservation update(@PathVariable Long id, @RequestBody Reservation reservation) {
        return reservationService.update(id, reservation);
    }

    @Operation(summary = "Supprimer une réservation",
            description = "Supprimer une réservation à partir de son identifiant")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        reservationService.deleteById(id);
    }
    @Operation(summary = "Lister les réservations",
            description = "Consulter toutes les réservations avec les infos essentielles du client et du véhicule")
    @GetMapping
    public List<ReservationResponseDto> getAll() {
        return reservationService.getAllReservations();
    }

    // GET http://localhost:8081/api/reservations/client/1
    @Operation(summary = "Réservations d'un client",
            description = "Consulter les réservations d'un client à partir de son identifiant")
    @GetMapping("/client/{idClient}")
    public List<ReservationResponseDto> getByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }


    @Operation(summary = "Réservations dont la date de début est postérieure à une date")
    @GetMapping("/debut-apres")
    public List<ReservationResponseDto> getDebutApres(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getReservationsDebutApres(date);
    }
}
