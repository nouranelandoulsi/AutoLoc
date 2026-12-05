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
    VehiculeResponseDto toDto(Vehicule vehicule);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque", target = "marque")
    @Mapping(source = "modele", target = "modele")
    @Mapping(source = "categorieVehicule", target = "categorie")
    @Mapping(source = "tarifJournalier", target = "tarifJournalier")
    @Mapping(target = "statut", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeRequestDto dto);

}