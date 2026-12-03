package tn.esprit.autoloc.service;

import java.time.LocalDate;
import java.util.List;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationResponseDto;

public interface IReservationService {
    Reservation create(Reservation reservation);
    Reservation findById(Long id);
    List<Reservation> findAll();
    Reservation update(Long id, Reservation reservation);
    void deleteById(Long id);
    List<ReservationResponseDto> getAllReservations();
    List<ReservationResponseDto> getReservationsByClient(Long idClient);
    List<ReservationResponseDto> getReservationsDebutApres(LocalDate date);

}