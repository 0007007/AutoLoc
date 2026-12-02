package tn.esprit.autolocapi.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.domain.Equipement;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.repository.AgenceRepository;
import tn.esprit.autolocapi.repository.EquipementRepository;
import tn.esprit.autolocapi.repository.VehiculeRepository;
import tn.esprit.autolocapi.web.dto.VehiculeResponseDto;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class VehiculeServiceImp implements IVehiculeService {

    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;

    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {

        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {

        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehiculeById(Long id) {

        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public List<Vehicule> getAllVehicule() {

        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule supprimerVehiculeById(Long id) {
        Vehicule vehicule = getVehiculeById(id);
        if (vehicule != null) {
            vehiculeRepository.deleteById(id);
        }
        return vehicule;
    }

    @Override
    public Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        Agence agence = agenceRepository.findById(idAgence).orElse(null);
        if (vehicule == null || agence == null) {
            return vehicule;
        }
        // affectation du vehicule à l'agence
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignedAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = agenceRepository.findById(idAgence).orElse(null);
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement).orElse(null);
        if (vehicule == null || equipement == null) {
            return vehicule;
        }
        // affectation de l'équipement au vehicule
        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new ArrayList<>());
        }
        if (!vehicule.getEquipements().contains(equipement)) {
            vehicule.getEquipements().add(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignedAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        if (vehicule == null || vehicule.getAgence() == null
                || !vehicule.getAgence().getIdAgence().equals(idAgence)) {
            return vehicule;
        }
        // désaffectation du vehicule de l'agence
        vehicule.setAgence(null);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule unassignedEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = getVehiculeById(idVehicule);
        if (vehicule == null || vehicule.getEquipements() == null) {
            return vehicule;
        }
        // désaffectation de l'équipement du vehicule
        vehicule.getEquipements().removeIf(e -> e.getIdEquipement().equals(idEquipement));
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule addVehiculeWithEquipementAssignToAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = agenceRepository.findById(idAgence).orElse(null);
        if (agence != null) {
            vehicule.setAgence(agence);
        }
        // les équipements envoyés dans le body sont persistés grâce à cascade = PERSIST
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public VehiculeResponseDto toDto(Vehicule vehicule) {
        if (vehicule == null) {
            return null;
        }
        VehiculeResponseDto dto = new VehiculeResponseDto();
        dto.setIdVehicule(vehicule.getIdVehicule());
        dto.setImmatriculation(vehicule.getImmatriculation());
        dto.setMarque(vehicule.getMarque());
        dto.setModele(vehicule.getModele());
        dto.setCategorie(vehicule.getCategorie());
        dto.setTarifJournalier(vehicule.getTarifJournalier());
        dto.setNomAgence(vehicule.getAgence() != null ? vehicule.getAgence().getNom() : null);
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDto getVehiculeDto(Long id) {
        return toDto(getVehiculeById(id));
    }

}
