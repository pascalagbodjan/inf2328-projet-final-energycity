/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.controllers;

import energycity.models.Game;
import energycity.models.PowerPlant;
import energycity.models.PowerPlantType;
import energycity.models.Residence;
import energycity.models.ResidenceLevel;
import java.util.List;

/**
 * Contrôleur gérant les constructions et améliorations
 * Responsable de valider et exécuter les actions de construction
 */

/**
 *
 * @author victoire
 */
public class ConstructionController {
    
    private final Game game;
    
    /**
     * Constructeur du contrôleur de construction
     * @param game Instance du jeu
     */
    public ConstructionController(Game game) {
        this.game = game;
    }
    
    // === Gestion des centrales électriques ===
    
    /**
     * Construit une nouvelle centrale électrique
     * @param type Type de centrale à construire
     * @return true si la construction a réussi, false sinon
     */
    public boolean buildPowerPlant(PowerPlantType type) {
        double cost = type.getBaseCost();
        
        // Vérifie si le joueur a assez d'argent
        if (!this.game.getState().hasEnoughMoney(cost)) {
            return false;
        }
        
        return this.game.buildPowerPlant(type); // Retourne true si la construction de la centrale a réussi
    }
    
    /**
     * Améliore une centrale électrique existante
     * @param plantIndex Index de la centrale dans la liste
     * @return true si l'amélioration a réussi, false sinon
     */
    public boolean upgradePowerPlant(int plantIndex) {
        List<PowerPlant> plants = this.game.getCity().getPowerPlants();
        
        // Vérifie que l'index est valide
        if (plantIndex < 0 || plantIndex >= plants.size()) {
            return false;
        }
        
        PowerPlant plant = plants.get(plantIndex);
        double cost = plant.getUpgradeCost();
        
        // Vérifie si le joueur a assez d'argent
        if (!this.game.getState().hasEnoughMoney(cost)) {
            return false;
        }
        
        // Appelle le modèle pour améliorer la centrale
        return this.game.upgradePowerPlant(plant); // Retourne true si l'amélioration a réussi
    }
    

    
    /**
     * Obtient le coût de construction d'une centrale
     * @param type Type de centrale
     * @return Coût de construction
     */
    public double getPowerPlantCost(PowerPlantType type) {
        return type.getBaseCost();
    }
    
    /**
     * Obtient le coût d'amélioration d'une centrale
     * @param plantIndex Index de la centrale
     * @return Coût d'amélioration (0 si index invalide)
     */
    public double getPowerPlantUpgradeCost(int plantIndex) {
        List<PowerPlant> plants = this.game.getCity().getPowerPlants();
        
        if (plantIndex < 0 || plantIndex >= plants.size()) {
            return 0;
        }
        
        return plants.get(plantIndex).getUpgradeCost(); // Coût d'amélioration
    }
    
    /**
     * Vérifie si le joueur peut améliorer une centrale
     * @param plantIndex Index de la centrale
     * @return true si le joueur a assez d'argent
     */
    public boolean canUpgradePowerPlant(int plantIndex) {
        List<PowerPlant> plants = this.game.getCity().getPowerPlants();
        
        if (plantIndex < 0 || plantIndex >= plants.size()) {
            return false;
        }
        
        double cost = plants.get(plantIndex).getUpgradeCost();
        return this.game.getState().hasEnoughMoney(cost);
    }
    
    // === Gestion des résidences ===
    
    /**
     * Construit une nouvelle résidence
     * @param level Niveau de la résidence
     * @return true si la construction a réussi
     */
    public boolean buildResidence(ResidenceLevel level) {
        return this.game.buildResidence(level);
    }
    
    // === Statistiques et informations ===
    
    /**
     * Obtient le nombre total de centrales
     * @return Nombre de centrales
     */
    public int getTotalPowerPlants() {
        return this.game.getCity().getPowerPlants().size();
    }
    
    /**
     * Obtient le nombre total de résidences
     * @return Nombre de résidences
     */
    public int getTotalResidences() {
        return this.game.getCity().getResidences().size(); 
    }
    
    /**
     * Obtient la liste des centrales
     * @return Liste des centrales
     */
    public List<PowerPlant> getPowerPlants() {
        return this.game.getCity().getPowerPlants(); 
    }
    
    /**
     * Obtient la liste des résidences
     * @return Liste des résidences
     */
    public List<Residence> getResidences() {
        return this.game.getCity().getResidences();
    }
}
