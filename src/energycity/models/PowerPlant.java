/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.models;

/**
 * Classe représentant une centrale électrique
 * Chaque centrale a un type, un niveau (1-3), et produit de l'énergie
 */

/**
 *
 * @author pasca
 */
public class PowerPlant {
    
    public static final int MAX_LEVEL = 3;
    
    private PowerPlantType type;
    private int level;
    private boolean active; // État de fonctionnement de la centrale
    private double production;          // Production actuelle en kW
    private double maintenanceCost;     // Coût de maintenance par cycle
    private double constructionCost;    // Coût de construction/amélioration
    
    /**
     * Constructeur créant une centrale de type donné au niveau 1
     * @param type Type de centrale
     */
    public PowerPlant(PowerPlantType type) {
        this(type, 1);
    }
    
    /**
     * Constructeur créant une centrale avec type et niveau spécifiques
     * @param type Type de centrale
     * @param level Niveau de la centrale (1-3)
     */
    public PowerPlant(PowerPlantType type, int level) {
        if (level < 1 || level > MAX_LEVEL) {
            throw new IllegalArgumentException("Le niveau doit être entre 1 et " + MAX_LEVEL);
        }
        this.type = type;
        this.level = level;
        this.active = true; // Centrale est active par défaut
        this.updateStats();
    }
    
    /**
     * Mis à jour des statistiques de la centrale en fonction du type et niveau
     */
    private void updateStats() {
        this.production = type.getProductionForLevel(this.level);
        this.maintenanceCost = type.getMaintenanceForLevel(this.level);
        this.constructionCost = type.getCostForLevel(this.level);
    }
    
    /**
     * Calcule le coût d'exploitation par cycle
     * @return Coût d'exploitation par cycle
     */
    public double getOperationCost() {
        return type.getOperationCostForLevel(this.level);
    }
    
    /**
     * Calcule le coût total par cycle (maintenance + exploitation) seulement s'il est actif
     * @return Coût total par cycle
     */
    public double getTotalCostPerCycle() {
        if (!active) {
            return 0.0; // Pas de coût si la centrale est arrêtée
        }
        return maintenanceCost + getOperationCost();
    }
    
    // Getters
    
    public PowerPlantType getType() {
        return this.type;
    }
    
    public int getLevel() {
        return this.level;
    }
    
    public double getProduction() {
        if (!active) {
            return 0.0; // Pas de production si la centrale est arrêtée
        }
        return this.production;
    }
    
    public double getMaintenanceCost() {
        return this.maintenanceCost;
    }
    
    public double getConstructionCost() {
        return this.constructionCost;
    }
    
    /**
     * Améliore la centrale d'un niveau
     * @return Coût de l'amélioration
     * @throws IllegalStateException si la centrale est déjà au niveau maximum
     */
    public double upgrade() {
        if (this.level >= MAX_LEVEL) {
            throw new IllegalStateException("Centrale déjà au niveau maximum (" + MAX_LEVEL + ")");
        }
        this.level++;
        double upgradeCost = type.getCostForLevel(this.level);
        this.updateStats();
        return upgradeCost;
    }
    
    /**
     * Vérifie si la centrale peut être améliorée
     * @return true si pas encore au niveau maximum
     */
    public boolean canUpgrade() {
        return this.level < MAX_LEVEL;
    }
    
    /**
     * Calcule le coût d'amélioration au niveau suivant
     * @return Coût de la prochaine amélioration, 0 si déjà au maximum
     */
    public double getUpgradeCost() {
        if (!canUpgrade()) {
            return 0;
        }
        return this.type.getCostForLevel(this.level + 1);
    }
    
    /**
     * Retourne l'impact environnemental de cette centrale
     * @return Score de pollution
     */
    public double getPollutionImpact() {
        return this.type.getPollutionFactor() * this.production;
    }
    
    @Override
    public String toString() {
        return String.format("%s Level %d (Production: %.1f kW, Maintenance: %.1f$)",
                this.type.getName(), level, production, maintenanceCost);
    }
    
    /**
     * Vérifie si la centrale est active
     */
    public boolean isActive() {
        return active;
    }
    
    /**
     * Activer ou désactiver la centrale
     */
    public void setActive(boolean active) {
        this.active = active;
    }
    
    /**
     * Arrêter la centrale (pour fonds de roulement insuffisants)
     */
    public void shutdown() {
        this.active = false;
    }
    
    /**
     * Redémarrer la centrale
     */
    public void startup() {
        this.active = true;
    }
}

