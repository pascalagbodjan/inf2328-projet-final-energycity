/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.models;

/**
 * Énumération représentant les différents types de centrales électriques
 * Chaque type a ses propres caractéristiques de coût, production et maintenance
 */

/**
 *
 * @author pasca
 */
public enum PowerPlantType {
    COAL("Centrale à Charbon", 800, 400, 40, 0.8),      // Production: 400 kW - moins cher à construire mais coûteux à exploiter
    SOLAR("Centrale Solaire", 2000, 250, 15, 0.05),  // Production: 250 kW - cher à construire mais économique
    WIND("Centrale Éolienne", 1600, 300, 30, 0.1);     // Production: 300 kW - compromis entre les deux précédents
    
    private final String name;
    private final double baseCost;              // Coût de construction niveau 1
    private final double baseProduction;        // Production niveau 1 (en kW)
    private final double baseMaintenance;       // Coût de maintenance par cycle
    private final double pollutionFactor;       // Facteur de pollution (0-1)
    
    /**
     * Constructeur de l'énumération
     * @param name Nom de la centrale
     * @param baseCost Coût de construction de base
     * @param baseProduction Production de base (kW)
     * @param baseMaintenance Coût de maintenance de base
     * @param pollutionFactor Facteur de pollution
     */
    PowerPlantType(String name, double baseCost, double baseProduction, 
                   double baseMaintenance, double pollutionFactor) {
        this.name = name;
        this.baseCost = baseCost;
        this.baseProduction = baseProduction;
        this.baseMaintenance = baseMaintenance;
        this.pollutionFactor = pollutionFactor;
    }
    
    public String getName() {
        return this.name;
    }
    
    public double getBaseCost() {
        return this.baseCost;
    }
    
    public double getBaseProduction() {
        return this.baseProduction;
    }
    
    public double getBaseMaintenance() {
        return this.baseMaintenance;
    }
    
    public double getPollutionFactor() {
        return this.pollutionFactor;
    }
    
    /**
     * Calcule le coût de construction pour un niveau donné
     * @param level Niveau de la centrale
     * @return Coût de construction
     */
    public double getCostForLevel(int level) {
        return this.baseCost * Math.pow(Constants.UPGRADE_COST_MULTIPLIER, level - 1);
    }
    
    /**
     * Calcule la production pour un niveau donné
     * @param level Niveau de la centrale
     * @return Production en kW
     */
    public double getProductionForLevel(int level) {
        return this.baseProduction * Math.pow(Constants.PRODUCTION_MULTIPLIER, level - 1);
    }
    
    /**
     * Calcule le coût de maintenance pour un niveau donné
     * @param level Niveau de la centrale
     * @return Coût de maintenance par cycle
     */
    public double getMaintenanceForLevel(int level) {
        return this.baseMaintenance * level;
    }
    
    /**
     * Retourne le coût d'exploitation par cycle
     * Ces coûts sont en plus de la maintenance et dépendent du type de centrale
     * @return Coût d'exploitation par cycle
     */
    public double getOperationCost() {
        switch (this) {
            case COAL:
                return Constants.COAL_OPERATION_COST;
            case SOLAR:
                return Constants.SOLAR_OPERATION_COST;
            case WIND:
                return Constants.WIND_OPERATION_COST;
            default:
                return 0.0;
        }
    }
    
    /**
     * Calcule le coût d'exploitation pour un niveau donné
     * Le coût d'exploitation augmente avec le niveau car plus de production
     * @return Coût d'exploitation total par cycle
     */
    public double getOperationCostForLevel(int level) {
        return getOperationCost() * level;
    }
}

