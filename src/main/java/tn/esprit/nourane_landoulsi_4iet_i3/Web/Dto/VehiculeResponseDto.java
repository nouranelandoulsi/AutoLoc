package tn.esprit.nourane_landoulsi_4iet_i3.Web.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.CategorieVehicule;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeResponseDto {
    private Long idVehicule;
    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorieVehicule;
    private BigDecimal tarifJournalier;
    private String statut;
    private String nomAgence;
}