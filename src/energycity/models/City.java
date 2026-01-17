/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant la ville avec ses résidences et centrales électriques
 */

/**
 *
 * @author pasca
 */
public class City {
    private String name;
    private final List<Residence> residences; // Liste des résidences dans la ville
    private final List<PowerPlant> powerPlants; // Liste des centrales électriques dans la ville
    
    /**
     * Constructeur créant une ville avec un nom
     * @param name Nom de la ville
     */
    public City(String name) {
        this.name = name;
        this.residences = new ArrayList<>();
        this.powerPlants = new ArrayList<>();
    }
    
    // Getters et Setters
    
    public String getName() {
        return this.name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public List<Residence> getResidences() {
        return new ArrayList<>(this.residences);
    }
    
    public List<PowerPlant> getPowerPlants() {
        return new ArrayList<>(this.powerPlants);
    }
    
    // Gestion des résidences
        
    /**
     * Crée et ajoute une nouvelle résidence d'un niveau donné
     * @param level Niveau de la résidence
     * @return La résidence créée
     */
    public Residence buildResidence(ResidenceLevel level) {
        Residence residence = new Residence(level);
        this.residences.add(residence);
        return residence;
    }
    
    // Gestion des centrales
      
    /**
     * Construit une nouvelle centrale d'un type donné
     * @param type Type de centrale
     * @return La centrale créée
     */
    public PowerPlant buildPowerPlant(PowerPlantType type) {
        PowerPlant plant = new PowerPlant(type);
        this.powerPlants.add(plant);
        return plant;
    }
    
    // Calculs globaux
    
    /**
     * Calcule la production totale d'énergie de la ville
     * @return Production totale en kW
     */
    public double getTotalProduction() {
        return this.powerPlants.stream()
                .mapToDouble(PowerPlant::getProduction)
                .sum();
    }
    
    /**
     * Calcule la demande totale en énergie de la ville
     * @return Demande totale en kW
     */
    public double getTotalDemand() {
        return this.residences.stream()
                .mapToDouble(Residence::getEnergyDemand)
                .sum();
    }
    
    /**
     * Calcule le coût total de maintenance des centrales
     * @return Coût total de maintenance
     */
    public double getTotalMaintenanceCost() {
        return this.powerPlants.stream()
                .mapToDouble(PowerPlant::getMaintenanceCost)
                .sum();
    }
    
    /**
     * Calcule le coût total d'exploitation des centrales par cycle
     * @return Coût total d'exploitation
     */
    public double getTotalOperationCost() {
        return this.powerPlants.stream()
                .mapToDouble(PowerPlant::getOperationCost)
                .sum();
    }
    
    /**
     * Calcule le revenu potentiel total de toutes les résidences
     * @return Revenu potentiel total
     */
    public double getTotalPotentialRevenue() {
        return this.residences.stream()
                .mapToDouble(Residence::getPotentialRevenue)
                .sum();
    }
    
    /**
     * Vérifie si la production d'énergie est suffisante
     * @return true si production >= demande
     */
    public boolean hasEnoughEnergy() {
        return this.getTotalProduction() >= this.getTotalDemand();
    }
    
    /**
     * Calcule le ratio production/demande
     * @return Ratio
     */
    public double getEnergyRatio() {
        double demand = this.getTotalDemand();
        if (demand == 0) return Double.POSITIVE_INFINITY;
        return this.getTotalProduction() / demand;
    }
    
    /**
     * Compte le nombre de résidences satisfaites en énergie
     * @return Nombre de résidences satisfaites
     */
    public int getSatisfiedResidencesCount() {
        return (int) residences.stream()
                .filter(Residence::isEnergySatisfied)
                .count();
    }    
    /**
     * Retourne le pourcentage de satisfaction énergétique
     * @return Pourcentage de résidences satisfaites
     */
    public double getSatisfactionPercentage() {
        if (residences.isEmpty()) {
            return 100.0; // 100% si aucune résidence
        }
        return (double) getSatisfiedResidencesCount() / residences.size() * 100.0;
    }
    
    /**
     * Calcule le bonheur global de la ville (moyenne des bonheurs individuels)
     * @return Bonheur global en pourcentage
     */
    public double getGlobalHappiness() {
        if (residences.isEmpty()) {
            return 100.0; // 100% si aucune résidence
        }
        
        double totalHappiness = residences.stream()
                .mapToDouble(Residence::getHappiness)
                .sum();
        
        return (totalHappiness / residences.size()) * 100.0; // Conversion en pourcentage
    }
    
    /**
     * Met à jour le bonheur de toutes les résidences
     * Appelé à chaque cycle de jeu
     */
    public void updateResidenceHappiness() {
        residences.forEach(Residence::updateHappiness);
    }
      
    /**
     * Calcule l'impact total de pollution de la ville
     * @return Score de pollution total
     */
    public double getTotalPollution() {
        return powerPlants.stream()
                .mapToDouble(PowerPlant::getPollutionImpact)
                .sum();
    }
    
    // Gestion continue de l'électricité
    
    /**
     * Retourne la puissance électrique actuellement consommée par les résidences satisfaites
     * @return Puissance consommée en kW
     */
    public double getCurrentConsumption() {
        return residences.stream()
                .filter(Residence::isEnergySatisfied)
                .mapToDouble(Residence::getEnergyDemand)
                .sum();
    }
    
    /**
     * Retourne la puissance électrique disponible pour de nouveaux contrats
     * Calcul dynamique : Production totale - Consommation actuelle
     * @return Puissance disponible en kW
     */
    public double getAvailablePower() {
        double totalProduction = getTotalProduction();
        double currentConsumption = getCurrentConsumption();
        return Math.max(0, totalProduction - currentConsumption);
    }
    
    /**
     * Retourne la production totale de toutes les centrales
     * @return Production totale en kW
     */
    public double getTotalProductionCapacity() {
        return getTotalProduction();
    }
    
    
    /**
     * Redistribue l'électricité après arrêt de centrales
     * Marque certaines résidences comme non satisfaites si nécessaire
     */
    public void redistributeElectricity() {
        double availablePower = getAvailablePower();
        double totalDemand = getTotalDemand();
        
        if (availablePower >= totalDemand) {
            // Assez d'électricité pour tout le monde
            for (Residence residence : residences) {
                residence.setEnergySatisfied(true);
            }
            return;
        }
        
        // Pas assez d'électricité, il faut choisir qui satisfaire
        System.out.println(String.format("Redistribution électrique: %.0f kW disponible pour %.0f kW demandé", 
                          availablePower, totalDemand));
        
        // Trier les résidences par priorité
        List<Residence> sortedResidences = new ArrayList<>(residences);
        sortedResidences.sort((a, b) -> Integer.compare(b.getLevel().ordinal(), a.getLevel().ordinal()));
        
        double remainingPower = availablePower;
        int satisfiedCount = 0;
        
        // Satisfaire les résidences dans l'ordre de priorité
        for (Residence residence : sortedResidences) {
            double demand = residence.getEnergyDemand();
            
            if (remainingPower >= demand) {
                residence.setEnergySatisfied(true);
                remainingPower -= demand;
                satisfiedCount++;
            } else {
                residence.setEnergySatisfied(false);
            }
        }
        
        System.out.println(String.format("Résidences: %d/%d satisfaites après redistribution", 
                          satisfiedCount, residences.size()));
    }
    
    @Override
    public String toString() {
        return String.format("City: %s | Residences: %d | Power Plants: %d | Production: %.1f kW | Consumed: %.1f kW | Available: %.1f kW",
                this.name, this.residences.size(), this.powerPlants.size(), 
                this.getTotalProduction(), this.getCurrentConsumption(), this.getAvailablePower());
    }
}
