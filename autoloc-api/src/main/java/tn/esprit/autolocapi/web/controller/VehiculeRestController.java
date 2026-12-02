package tn.esprit.autolocapi.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.service.VehiculeServiceImp;
import tn.esprit.autolocapi.web.dto.VehiculeResponseDto;

@RequestMapping("vehicule")
@RequiredArgsConstructor
@RestController

public class VehiculeRestController {
    private final VehiculeServiceImp vehiculeServiceImp;

    @PostMapping
    public Vehicule addVehicule(@RequestBody Vehicule vehicule){
        return vehiculeServiceImp.ajouterVehicule(vehicule);
    }

    @GetMapping("/{id}")
    public Vehicule getVehiculeById(@PathVariable long id){
    return vehiculeServiceImp.getVehiculeById(id);
    }

    @GetMapping("/dto/{id}")
    public VehiculeResponseDto getVehiculeDtoById(@PathVariable Long id){
        return vehiculeServiceImp.getVehiculeDto(id);
    }

    @PutMapping
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule){
        return  vehiculeServiceImp.modifierVehicule(vehicule);
    }

    @DeleteMapping("/{id}")
    public void deleteVehiculeById(@PathVariable long id){
        vehiculeServiceImp.supprimerVehiculeById(id);
    }

    @PutMapping("/assign/{idVehicule}/{idAgence}")
    public Vehicule assignVehiculeToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence){
        return vehiculeServiceImp.assignVehiculeToAgence(idVehicule, idAgence);
    }

    @PutMapping("/{idAgence}")
    public Vehicule assignedAgence(@RequestBody Vehicule vehicule, @PathVariable Long idAgence){
        return vehiculeServiceImp.assignedAgence(vehicule, idAgence);
    }

    @PutMapping("/unassign/{idVehicule}/{idAgence}")
    public Vehicule unassignedAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence){
        return vehiculeServiceImp.unassignedAgence(idVehicule, idAgence);
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule assignVehiculeToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return vehiculeServiceImp.assignVehiculeToEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}/unassign")
    public Vehicule unassignedEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return vehiculeServiceImp.unassignedEquipement(idVehicule, idEquipement);
    }

    @PostMapping("/{idAgence}")
    public Vehicule addVehiculeWithEquipementAssignToAgence(@RequestBody Vehicule vehicule,
                                                            @PathVariable Long idAgence){
        return vehiculeServiceImp.addVehiculeWithEquipementAssignToAgence(vehicule, idAgence);
    }

}
