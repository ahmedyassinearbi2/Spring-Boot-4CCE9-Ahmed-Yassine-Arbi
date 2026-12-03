package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.service.IClientService;

import java.util.List;

@Tag(name = "Gestion Client", description = "Ajout et consultation des clients via DTO")
@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final IClientService clientService;

    // POST http://localhost:8081/api/clients
    @Operation(summary = "Ajouter un client",
            description = "Créer un client à partir d'un ClientRequestDto (nom et prénom obligatoires)")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClientResponseDto create(@Valid @RequestBody ClientRequestDto dto) {
        return clientService.createClient(dto);
    }

    // GET http://localhost:8081/api/clients/1
    @Operation(summary = "Consulter un client",
            description = "Récupérer un client à partir de son identifiant")
    @GetMapping("/{id}")
    public ClientResponseDto getById(@PathVariable Long id) {
        return clientService.getClientById(id);
    }

    @Operation(summary = "Nombre de réservations par client")
    @GetMapping("/count-reservations")
    public List<Object[]> countReservationsByClient() {
        return clientService.countReservationsByClient();
    }
}