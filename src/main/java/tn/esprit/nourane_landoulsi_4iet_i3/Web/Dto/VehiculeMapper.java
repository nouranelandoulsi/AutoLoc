package tn.esprit.nourane_landoulsi_4iet_i3.Web.Dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.Vehicule;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "idVehicule", source = "idVehicule")
    @Mapping(target = "immatriculation", source = "immatriculation")
    @Mapping(target = "marque", source = "marque")
    @Mapping(target = "modele", source = "modele")
    @Mapping(target = "categorieVehicule", source = "categorie")
    @Mapping(target = "tarifJournalier", source = "tarifJournalier")
    @Mapping(target = "statut", source = "statut")
    @Mapping(target = "nomAgence", source = "agence.nom")
    VehiculeDto toDto(Vehicule vehicule);
}