package tn.esprit.nourane_landoulsi_4iet_i3.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.CategorieVehicule;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.Vehicule;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    Vehicule findFirstByMarque(String marque);
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);
    List<Vehicule> findByCategorieAndAgence_Nom(CategorieVehicule categorie, String nomAgence );
    @Query("SELECT v FROM Vehicule v " +
            "JOIN v.agence a " +
            "WHERE v.categorie = :cat " +
            "AND a.nom = :nomAgence")
    List<Vehicule> rechercheParCategorieEtNomAgence(@Param("cat") CategorieVehicule cat,
                                                    @Param("nomAgence") String nomAgence);

}