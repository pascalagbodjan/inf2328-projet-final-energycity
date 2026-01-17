/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.models;

/**
 * Classe représentant une résidence dans la ville
 * Chaque résidence a un niveau, une demande énergétique et un pouvoir d'achat
 */

/**
 *
 * @author pasca
 */
public class Residence {
    
    private ResidenceLevel level;
    private double energyDemand;   // Demande en kW
    private double buyingPower;    // Pouvoir d'achat en $
    private boolean energySatisfied; // Indique si la résidence est alimentée
    private double happiness;      // Bonheur individuel de la résidence entre 0 et 1
    
    /**
     * Constructeur créant une résidence avec un niveau donné
     * Les valeurs de demande et pouvoir d'achat sont générées aléatoirement
     * @param level Niveau de la résidence
     */
    public Residence(ResidenceLevel level) {
        this.level = level;
        this.energyDemand = this.level.generateRandomEnergyDemand();
        this.buyingPower = this.level.generateRandomBuyingPower();
        this.energySatisfied = false;
        this.happiness = Constants.RESIDENCE_INITIAL_HAPPINESS; // Commence à 1.0
    }
    
    /**
     * Constructeur avec valeurs spécifiques (on pourra l'utiliser pour des tests unitaires)
     * @param level Niveau de la résidence
     * @param energyDemand Demande énergétique
     * @param buyingPower Pouvoir d'achat
     */
    public Residence(ResidenceLevel level, double energyDemand, double buyingPower) {
        this.level = level;
        this.energyDemand = energyDemand;
        this.buyingPower = buyingPower;
        this.energySatisfied = false;
        this.happiness = Constants.RESIDENCE_INITIAL_HAPPINESS; // Commence à 1.0
    }
    
    // Getters et Setters
    
    public ResidenceLevel getLevel() {
        return this.level;
    }
    
    public void setLevel(ResidenceLevel level) {
        this.level = level;
    }
    
    public double getEnergyDemand() {
        return this.energyDemand;
    }
    
    public void setEnergyDemand(double energyDemand) {
        this.energyDemand = energyDemand;
    }
    
    public double getBuyingPower() {
        return this.buyingPower;
    }
    
    public void setBuyingPower(double buyingPower) {
        this.buyingPower = buyingPower;
    }
    
    public boolean isEnergySatisfied() {
        return this.energySatisfied;
    }
    
    public void setEnergySatisfied(boolean energySatisfied) {
        this.energySatisfied = energySatisfied;
        // Quand une résidence devient satisfaite, son bonheur revient à 1.0
        if (energySatisfied) {
            this.happiness = Constants.HAPPINESS_SATISFIED_VALUE;
        }
    }
    
    public double getHappiness() {
        return this.happiness;
    }
    
    /**
     * Met à jour le bonheur de la résidence selon son statut électrique
     * Appelé à chaque cycle de jeu
     */
    public void updateHappiness() {
        if (!this.energySatisfied) {
            // Diminue le bonheur si pas d'électricité
            this.happiness -= Constants.HAPPINESS_DECREASE_NO_ELECTRICITY;
            // Le bonheur ne peut pas descendre en dessous de 0
            if (this.happiness < 0) {
                this.happiness = 0;
            }
        }
    }
    
    
    /**
     * Fournire de l'électricité à cette résidence
     * @param availablePower Puissance électrique disponible
     * @return Le montant payé par la résidence, 0 si on a pas assez de puissance
     */
    public double buyElectricity(double availablePower) {
        // Vérifie si on a assez de puissance pour satisfaire la demande
        if (availablePower >= this.energyDemand && !this.energySatisfied) {
            // Calcule le prix : demande × prix unitaire (soit le pouvoir d'achat de la résidence)
            double payment = this.energyDemand * this.buyingPower;
            
            // Marque la résidence comme satisfaite et on remet son bonheur à 1.0
            this.setEnergySatisfied(true);
            
            // Retourne le montant payé
            return payment;
        }
        
        return 0; // Pas assez de puissance ou déjà satisfaite
    }
    
    /**
     * Regénère aléatoirement la demande énergétique de cette résidence
     * Simule une nouvelle demande d'électricité
     */
    public void regenerateEnergyDemand() {
        this.energyDemand = this.level.generateRandomEnergyDemand();
        this.energySatisfied = false; // Devient automatiquement insatisfaite
    }
    
    /**
     * Simule une nouvelle demande d'électricité pour cette résidence
     * Regénère à la fois la demande et le prix
     */
    public void generateNewDemand() {
        this.energyDemand = this.level.generateRandomEnergyDemand();
        this.buyingPower = this.level.generateRandomBuyingPower();
        this.energySatisfied = false;
    }
    
    /**
     * Vérifie si cette résidence peut être servie avec la puissance disponible
     * @param availablePower Puissance disponible
     * @return true si elle peut être servie
     */
    public boolean canBeServed(double availablePower) {
        return availablePower >= this.energyDemand && !this.energySatisfied;
    }
    
    /**
     * Calcule le revenu potentiel de cette résidence
     * @return Revenu en vendant de l'électricité à cette résidence
     */
    public double getPotentialRevenue() {
        return this.energyDemand * this.buyingPower;
    }
    
    @Override
    public String toString() {
        return String.format("%s (Demand: %.1f kW, Buying Power: %.1f$, Satisfied: %s)",
                this.level.name(), this.energyDemand, this.buyingPower, this.energySatisfied ? "Yes" : "No");
    }
}

