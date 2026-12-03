package tn.esprit.autoloc.service;

import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService extends IGenericService<Vehicule, Long> {
    double calculTarif(Vehicule vehicule, int nbJours, VehiculeOffre offre);
    Vehicule desaffecter(Long id);
    Vehicule affecter(Long id, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    List<Vehicule> findByTarifMinimum(BigDecimal tarif);
    Vehicule findByImmatriculation(String immatriculation);
    List<Vehicule> findByAgenceEffectifMinimum(int effectif);
    List<String> findAllMarques();
    List<Vehicule> findByTarifSuperieurMoyenne();
    Vehicule createDefault();
}