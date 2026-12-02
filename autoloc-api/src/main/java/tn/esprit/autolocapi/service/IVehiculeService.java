package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.web.dto.VehiculeResponseDto;

import java.util.List;

public interface IVehiculeService {
    public Vehicule ajouterVehicule (Vehicule vehicule);
    public Vehicule modifierVehicule (Vehicule vehicule);
    public Vehicule getVehiculeById (Long id);
    public List<Vehicule> getAllVehicule ();
    public Vehicule supprimerVehiculeById (Long id);
    Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence);
    Vehicule assignedAgence(Vehicule vehicule, Long idAgence);
    Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement);
    Vehicule unassignedAgence(Long idVehicule, Long idAgence);
    Vehicule unassignedEquipement(Long idVehicule, Long idEquipement);
    Vehicule addVehiculeWithEquipementAssignToAgence(Vehicule vehicule, Long idAgence);
    VehiculeResponseDto toDto(Vehicule vehicule);
    VehiculeResponseDto getVehiculeDto(Long id);
}
