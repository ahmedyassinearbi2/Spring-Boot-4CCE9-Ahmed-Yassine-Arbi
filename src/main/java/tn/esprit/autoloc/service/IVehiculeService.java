package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.util.List;
import tn.esprit.autoloc.domain.Vehicule;

public interface IVehiculeService {
    Vehicule create(Vehicule vehicule);
    Vehicule findById(Long id);
    List<Vehicule> findAll();
    Vehicule update(Long id, Vehicule vehicule);
    void deleteById(Long id);
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> getVehiculesByMarque(String marque);
    List<Vehicule> getVehiculesByMarqueContaining(String texte);
    List<Vehicule> getVehiculesByTarifSuperieurA(BigDecimal tarif);
    List<Vehicule> getVehiculesDisponiblesByMarque(String marque);
    List<Vehicule> getVehiculesDisponiblesTarifCroissant();
    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Vehicule> getVehiculesByMarque(String marque);
    List<Vehicule> getVehiculesByMarqueContaining(String texte);
    List<Vehicule> getVehiculesByTarifSuperieurA(BigDecimal tarif);
    List<Vehicule> getVehiculesDisponiblesByMarque(String marque);
    List<Vehicule> getVehiculesDisponiblesTarifCroissant();
}