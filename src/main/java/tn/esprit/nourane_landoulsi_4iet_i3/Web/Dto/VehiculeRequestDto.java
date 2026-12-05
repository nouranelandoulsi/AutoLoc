package tn.esprit.nourane_landoulsi_4iet_i3.Web.Dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import tn.esprit.nourane_landoulsi_4iet_i3.Domain.CategorieVehicule;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VehiculeRequestDto {

    @NotBlank(message=" coucou immatricalution ne doit pas etre vide ")
    @Size (min=10, max=100)
    String immatriculation;
    String marque;
    String modele;
    CategorieVehicule categorieVehicule;
    BigDecimal tarifJournalier;
}