package fr.ece.autoloc.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeDTO {

    private Long idVehicule;
    private String marque;
    private String modele;
    private String immatriculation;
    private Double prixLocation;
    private String statut;
}