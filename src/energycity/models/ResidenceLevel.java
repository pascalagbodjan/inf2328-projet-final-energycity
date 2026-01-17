/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.models;

/**
 * Énumération représentant les différents niveaux de résidence
 * Chaque niveau a des besoins énergétiques et un pouvoir d'achat différents
 */

/**
 *
 * @author pasca
 */
public enum ResidenceLevel {
    SMALL_HOUSE(1, 25, 45, 0.40, 0.55),        // Demande: 25-45 kW, Pouvoir d'achat : 0.40-0.55 $/kW
    APARTMENT(2, 60, 100, 0.35, 0.50),         // Demande: 60-100 kW, Pouvoir d'achat: 0.35-0.50 $/kW  
    SKYSCRAPER(3, 120, 200, 0.30, 0.45);       // Demande: 120-200 kW, Pouvoir d'achat: 0.30-0.45 $/kW
    
    private final int level;
    private final double minEnergyDemand;  // en kW
    private final double maxEnergyDemand;  // en kW
    private final double minBuyingPower;   // en $
    private final double maxBuyingPower;   // en $
    
    /**
     * Constructeur de l'énumération
     * @param level Niveau de la résidence (1, 2, 3)
     * @param minEnergyDemand Demande minimale en énergie (kW)
     * @param maxEnergyDemand Demande maximale en énergie (kW)
     * @param minBuyingPower Pouvoir d'achat minimal ($)
     * @param maxBuyingPower Pouvoir d'achat maximal ($)
     */
    ResidenceLevel(int level, double minEnergyDemand, double maxEnergyDemand,
                   double minBuyingPower, double maxBuyingPower) {
        this.level = level;
        this.minEnergyDemand = minEnergyDemand;
        this.maxEnergyDemand = maxEnergyDemand;
        this.minBuyingPower = minBuyingPower;
        this.maxBuyingPower = maxBuyingPower;
    }
    
    public int getLevel() {
        return this.level;
    }
    
    public double getMinEnergyDemand() {
        return this.minEnergyDemand;
    }
    
    public double getMaxEnergyDemand() {
        return this.maxEnergyDemand;
    }
    
    public double getMinBuyingPower() {
        return this.minBuyingPower;
    }
    
    public double getMaxBuyingPower() {
        return this.maxBuyingPower;
    }
    
    /**
     * Génère une demande énergétique aléatoire dans l'intervalle du niveau
     * @return Demande énergétique aléatoire
     */
    public double generateRandomEnergyDemand() {
        return RandomUtils.randomBetween(this.minEnergyDemand, this.maxEnergyDemand); // Régénère la demande énergétique
    }
    
    /**
     * Génère un pouvoir d'achat aléatoire dans l'intervalle du niveau
     * @return Pouvoir d'achat aléatoire
     */
    public double generateRandomBuyingPower() {
        return RandomUtils.randomBetween(this.minBuyingPower, this.maxBuyingPower); // Régénère le pouvoir d'achat
    }
}
