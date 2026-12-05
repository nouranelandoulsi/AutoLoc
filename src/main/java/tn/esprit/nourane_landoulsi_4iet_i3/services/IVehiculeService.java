package tn.esprit.nourane_landoulsi_4iet_i3.services;

import tn.esprit.nourane_landoulsi_4iet_i3.Domain.CategorieVehicule;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.Vehicule;
import tn.esprit.nourane_landoulsi_4iet_i3.Web.Dto.VehiculeRequestDto;
import tn.esprit.nourane_landoulsi_4iet_i3.Web.Dto.VehiculeResponseDto;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule createVehicule(Vehicule vehicule);
    Vehicule getVehiculeById(Long id);
    Vehicule getVehiculeByName(String name);
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehiculeById(Long id);
    List<Vehicule> getAllVehicules();
    Vehicule findVehiculeByName(String name);

    Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence);
    Vehicule UnassignVehiculeToAgence(Long idVehicule, Long idAgence);
    Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement);
    Vehicule UnassignVehiculeToEquipement(Long idVehicule, Long idEquipement);
    Vehicule AddVehiculeAndaAssignedToAgences(Vehicule vehicule, long idAgence);
    Vehicule addVehiculeWithEquipementAndassignToAgences(Vehicule vehicule, Long idEquipement, Long idAgence);
    VehiculeResponseDto toDto(Vehicule vehicule);
    VehiculeResponseDto getVehiculeDtoById(Long id);
    Vehicule create(VehiculeRequestDto vehiculeRequestDto);
    List<Vehicule> getVehiculeCategorie(CategorieVehicule categorie);
    List<Vehicule> getVehiculesByCategorieAndTarifBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);
    List<Vehicule> getVehiculesByCategorieAndAgenceNom(CategorieVehicule categorie, String nomAgence);
    List<Vehicule> rechercheParCategorieEtNomAgence(CategorieVehicule cat, String nomAgence);
}
