package tn.esprit.nourane_landoulsi_4iet_i3.services.Impls;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.Agence;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.Equipement;
import tn.esprit.nourane_landoulsi_4iet_i3.Domain.Vehicule;
import tn.esprit.nourane_landoulsi_4iet_i3.Repositories.IAgenceRepository;
import tn.esprit.nourane_landoulsi_4iet_i3.Repositories.IEquipementRepository;
import tn.esprit.nourane_landoulsi_4iet_i3.Repositories.IVehiculeRepository;
import tn.esprit.nourane_landoulsi_4iet_i3.Web.Dto.VehiculeDto;
import tn.esprit.nourane_landoulsi_4iet_i3.Web.Dto.VehiculeMapper;
import tn.esprit.nourane_landoulsi_4iet_i3.services.IVehiculeService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeService implements IVehiculeService {

    private final IVehiculeRepository iVehiculeRepository;
    private final IAgenceRepository iAgenceRepository;
    private final IEquipementRepository iEquipementRepository;
    private final VehiculeMapper vehiculeMapper;

    // ---------- CRUD ----------

    @Override
    public Vehicule createVehicule(Vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehiculeById(Long id) {
        return iVehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehiculeById(Long id) {
        iVehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> getAllVehicules() {
        return iVehiculeRepository.findAll();
    }

    @Override
    public Vehicule getVehiculeByName(String name) {
        return iVehiculeRepository.findFirstByMarque(name);
    }

    @Override
    public Vehicule findVehiculeByName(String name) {
        return iVehiculeRepository.findFirstByMarque(name);
    }

    // ---------- Agence ----------

    @Override
    @Transactional
    public Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        Agence agence = iAgenceRepository.findById(idAgence).orElse(null);
        if (vehicule == null || agence == null) {
            return null;
        }
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule UnassignVehiculeToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        if (vehicule == null) {
            return null;
        }
        // on detache seulement si le vehicule appartient bien a cette agence
        if (vehicule.getAgence() != null
                && vehicule.getAgence().getIdAgence().equals(idAgence)) {
            vehicule.setAgence(null);
        }
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule AddVehiculeAndaAssignedToAgences(Vehicule vehicule, long idAgence) {
        Agence agence = iAgenceRepository.findById(idAgence).orElse(null);
        if (agence == null) {
            return null;
        }
        vehicule.setAgence(agence);
        return iVehiculeRepository.save(vehicule);
    }

    // ---------- Equipement ----------

    @Override
    @Transactional
    public Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        Equipement equipement = iEquipementRepository.findById(idEquipement).orElse(null);
        if (vehicule == null || equipement == null) {
            return null;
        }
        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new ArrayList<>());
        }
        boolean dejaAffecte = vehicule.getEquipements().stream()
                .anyMatch(e -> e.getIdEquipement().equals(idEquipement));
        if (!dejaAffecte) {
            vehicule.getEquipements().add(equipement);
        }
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule UnassignVehiculeToEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        if (vehicule == null) {
            return null;
        }
        if (vehicule.getEquipements() != null) {
            vehicule.getEquipements()
                    .removeIf(e -> e.getIdEquipement().equals(idEquipement));
        }
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule addVehiculeWithEquipementAndassignToAgences(Vehicule vehicule, Long idEquipement, Long idAgence) {
        Agence agence = iAgenceRepository.findById(idAgence).orElse(null);
        Equipement equipement = iEquipementRepository.findById(idEquipement).orElse(null);
        if (agence == null || equipement == null) {
            return null;
        }

        vehicule.setIdVehicule(null);   // on force une creation
        vehicule.setAgence(agence);

        List<Equipement> equipements = new ArrayList<>();
        equipements.add(equipement);
        vehicule.setEquipements(equipements);

        return iVehiculeRepository.save(vehicule);
    }

    // ---------- DTO (via MapStruct) ----------

    @Override
    public VehiculeDto toDto(Vehicule vehicule) {

        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    public VehiculeDto getVehiculeDtoById(Long id) {
        Vehicule vehicule = iVehiculeRepository.findById(id).orElse(null);
        return vehiculeMapper.toDto(vehicule);
    }
}
