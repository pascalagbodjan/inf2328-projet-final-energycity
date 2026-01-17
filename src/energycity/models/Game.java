/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe principale du jeu contenant toute la logique de simulation Gère la
 * ville, l'état du jeu et les mécaniques de gameplay
 */

/**
 *
 * @author pasca
 */
public class Game {

    private final String name; // Nom de la partie
    private City city;
    private GameState state; // État actuel du jeu
    private ViewUpdateListener viewUpdateListener; // Listener pour les mises à jour de l'interface
    
    /**
     * Interface pour notifier les changements nécessitant une mise à jour de l'interface
     */
    public interface ViewUpdateListener {
        void onPowerShutdown(List<PowerPlant> shutdownPlants, int unsatisfiedResidences, double budgetDeficit);
    }

    /**
     * Constructeur créant une nouvelle partie
     *
     * @param gameName Nom de la partie
     * @param cityName Nom de la ville
     */
    public Game(String gameName, String cityName) {
        this.name = gameName;
        this.city = new City(cityName);
        this.state = new GameState();
        initializeGame();
    }

    /**
     * Initialise le jeu avec des résidences de départ
     */
    private void initializeGame() {
        // Crée quelques résidences initiales
        for (int i = 0; i < Constants.INITIAL_RESIDENCES; i++) {
            ResidenceLevel level = ResidenceLevel.values()[RandomUtils.randomBetween(0, ResidenceLevel.values().length - 1)];
            this.city.buildResidence(level);
        }
    }

    // Getters
    public String getName() {
        return this.name;
    }

    public City getCity() {
        return this.city;
    }

    public GameState getState() {
        return this.state;
    }
    
    /**
     * Définit le listener pour les mises à jour de l'interface
     */
    public void setViewUpdateListener(ViewUpdateListener listener) {
        this.viewUpdateListener = listener;
    }

    // Actions du joueur
    /**
     * Construit une nouvelle centrale électrique
     *
     * @param type Type de centrale à construire
     * @return true si la construction a réussi, false sinon
     */
    public boolean buildPowerPlant(PowerPlantType type) {
        double cost = type.getBaseCost(); // Coût de construction de la centrale

        if (this.state.hasEnoughMoney(cost)) {
            this.state.spendMoney(cost); // Déduire l'argent
            this.city.buildPowerPlant(type); // Ajouter la centrale à la ville
            return true; // La construction a réussi
        }
        return false; // Pas assez d'argent, la construction échoue
    }

    /**
     * Améliore une centrale électrique existante
     *
     * @param powerPlant Centrale à améliorer
     * @return true si l'amélioration a réussi, false sinon
     */
    public boolean upgradePowerPlant(PowerPlant powerPlant) {
        double cost = powerPlant.getUpgradeCost(); // Coût de l'amélioration

        if (this.state.hasEnoughMoney(cost)) {
            this.state.spendMoney(cost); // Déduit l'argent
            powerPlant.upgrade();
            return true; // L'amélioration a réussi
        }
        return false; // Pas assez d'argent, l'amélioration échoue
    }

    /**
     * Construit une nouvelle résidence
     *
     * @param level Niveau de la résidence
     * @return true
     */
    public boolean buildResidence(ResidenceLevel level) {
        this.city.buildResidence(level);
        return true;
    }

    /**
     * Vend de l'électricité à une résidence spécifique
     * @param residence Résidence à servir
     * @return true si la vente a réussi, false sinon
     */
    public boolean sellElectricityToResidence(Residence residence) {
        // Vérifie si la résidence peut être servie
        if (residence.isEnergySatisfied()) {
            return false; // Déjà servie
        }
        
        // Vérifie si on a assez de puissance disponible pour un nouveau contrat
        double availablePower = this.city.getAvailablePower();
        
        // Vérifie si on peut fournir l'énergie demandée
        if (residence.canBeServed(availablePower)) {
            // Établit un contrat permanent avec la résidence
            double payment = residence.buyElectricity(availablePower);
            
            // Ajout de le l'argent au joueur
            this.state.addMoney(payment);
            
            System.out.println("Nouvelle vente: " + residence.getLevel() + 
                             String.format(" (%.1f kW à %.2f$/kW) = %.2f$", 
                             residence.getEnergyDemand(), residence.getBuyingPower(), payment));
            
            return true;
        }
        
        return false; // Pas assez de puissance
    }
    
    /**
     * Simule de nouvelles demandes d'électricité de manière aléatoire
     * Certaines résidences satisfaites redeviennent demandeuses (maximum de 4 par cycles)
     */
    private void simulateNewElectricityDemands() {
        List<Residence> residences = this.city.getResidences();
        int newDemandsCreated = 0;
        int maxNewDemands = 4; // Maximum 4 nouvelles demandes par cycle
        
        // Seulement 15% des résidences satisfaites génèrent une nouvelle demande
        double newDemandChance = 0.15;
        
        // rendre aléatoire l'ordre pour éviter de toujours prendre les mêmes résidences
        List<Residence> shuffledResidences = new ArrayList<>(residences);
        java.util.Collections.shuffle(shuffledResidences);
        
        for (Residence residence : shuffledResidences) {
            // Arrêter si on a atteint le maximum
            if (newDemandsCreated >= maxNewDemands) {
                break;
            }
            
            if (residence.isEnergySatisfied() && RandomUtils.chance(newDemandChance)) {
                // Cette résidence génère une nouvelle demande
                residence.generateNewDemand();
                newDemandsCreated++;
                System.out.println("Résidence " + residence.getLevel() + " génère une nouvelle demande: " + 
                                 String.format("%.1f kW à %.2f$/kW", residence.getEnergyDemand(), residence.getBuyingPower()));
            }
        }
        
        // Réduire aussi les changements de demandes non satisfaites à 10%
        double changeUnsatisfiedChance = 0.10;
        
        for (Residence residence : residences) {
            if (!residence.isEnergySatisfied() && RandomUtils.chance(changeUnsatisfiedChance)) {
                double oldDemand = residence.getEnergyDemand();
                residence.regenerateEnergyDemand();
                System.out.println("Résidence " + residence.getLevel() + " change sa demande: " + 
                                 String.format("%.1f kW → %.1f kW", oldDemand, residence.getEnergyDemand()));
            }
        }
        
        if (newDemandsCreated > 0) {
            System.out.println(newDemandsCreated + " nouvelles demandes d'électricité ce cycle (max " + maxNewDemands + ")");
        }
    }
    


    // Simulation du cycle
    /**
     * Traite un cycle de jeu complet - Distribue l'énergie - Calcule les
     * revenus - Paie les maintenances - Met à jour le bonheur - Vérifie les
     * conditions de défaite
     */
    public void processCycle() {
        if (this.state.getStatus() != GameStatus.RUNNING) {
            return;
        }
        
        // Le nouveau système d'énergie continue ne nécessite plus de reset

        // 1. Simule de nouvelles demandes d'électricité (certaines résidences redeviennent demandeuses)
        this.simulateNewElectricityDemands();

        // 2. Vérifie les fonds avant les coûts et gère les centrales
        this.managePowerPlantOperations();

        // 3. Met à jour le bonheur de toutes les résidences
        this.city.updateResidenceHappiness();

        // 4. Passe au cycle suivant
        this.state.nextCycle();

        // 5. Événements aléatoires (optionnel)
        this.processRandomEvents();

        // 6. Vérifie les conditions de défaite (bonheur global < 20%)
        double globalHappiness = this.city.getGlobalHappiness();
        if (this.state.isGameOver(globalHappiness)) {
            this.state.endGame();
        }
    }

    /**
     * Gère le fonctionnement des centrales en fonction des fonds disponibles
     */
    private void managePowerPlantOperations() {
        List<PowerPlant> powerPlants = city.getPowerPlants();
        double availableMoney = state.getMoney();
        
        // Calculer les coûts de toutes les centrales actives
        double totalCosts = 0.0;
        for (PowerPlant plant : powerPlants) {
            if (plant.isActive()) {
                totalCosts += plant.getTotalCostPerCycle();
            }
        }
        
        // Si on a assez d'argent
        if (availableMoney >= totalCosts) {
            // Redémarrer les centrales arrêtées si possible
            restartShutdownPlants();
            
            // Payer les coûts normalement
            state.spendMoney(totalCosts);
            
            System.out.println(String.format("Coûts par cycle: %.2f$ payés", totalCosts));
            return;
        }
        
        // Sinon, arrêter des centrales pour respecter le budget
        System.out.println(String.format("FONDS INSUFFISANTS! Disponible: %.2f$ | Requis: %.2f$", 
                          availableMoney, totalCosts));
        
        shutdownExpensivePlants(availableMoney);
        
        // Redistribuer l'électricité après arrêt des centrales
        city.redistributeElectricity();
    }
    
    /**
     * Redémarre les centrales arrêtées si on a maintenant les fonds
     */
    private void restartShutdownPlants() {
        List<PowerPlant> powerPlants = city.getPowerPlants();
        double availableMoney = state.getMoney();
        
        for (PowerPlant plant : powerPlants) {
            if (!plant.isActive()) {
                double costToRestart = plant.getTotalCostPerCycle();
                if (availableMoney >= costToRestart) {
                    plant.startup();
                    System.out.println("Centrale " + plant.getType().getName() + " redémarrée");
                }
            }
        }
    }
    
    /**
     * Arrête les centrales les plus chères jusqu'à respecter le budget
     */
    private void shutdownExpensivePlants(double budget) {
        List<PowerPlant> powerPlants = city.getPowerPlants();
        List<PowerPlant> shutdownPlants = new ArrayList<>();
        
        // Trier par coût décroissant (plus chères d'abord)
        powerPlants.sort((a, b) -> Double.compare(
            b.getTotalCostPerCycle(), a.getTotalCostPerCycle()));
        
        double remainingBudget = budget;
        double totalRequired = 0;
        
        // Calculer le coût total requis
        for (PowerPlant plant : powerPlants) {
            if (plant.isActive()) {
                totalRequired += plant.getTotalCostPerCycle();
            }
        }
        
        for (PowerPlant plant : powerPlants) {
            if (!plant.isActive()) continue; // Déjà arrêtée
            
            double plantCost = plant.getTotalCostPerCycle();
            
            // Si cette centrale coûte plus que le budget restant, on l'arrête
            if (plantCost > remainingBudget) {
                plant.shutdown();
                shutdownPlants.add(plant);
                System.out.println("Centrale " + plant.getType().getName() + 
                                 " arrêtée (coût: " + String.format("%.0f$", plantCost) + ")");
            } else {
                remainingBudget -= plantCost;
                state.spendMoney(plantCost);
            }
        }
        
        // Si des centrales ont été arrêtées, afficher le dialogue d'information
        if (!shutdownPlants.isEmpty()) {
            showPowerShutdownDialog(shutdownPlants, totalRequired - budget);
        }
    }
    
    /**
     * Affiche le dialogue d'information sur l'arrêt des centrales
     */
    private void showPowerShutdownDialog(List<PowerPlant> shutdownPlants, double budgetDeficit) {
        // Calculer le nombre de résidences non satisfaites après redistribution
        int unsatisfiedCount = 0;
        for (Residence residence : city.getResidences()) {
            if (!residence.isEnergySatisfied()) {
                unsatisfiedCount++;
            }
        }
        
        // Notifier les listeners du contrôleur de jeux pour afficher le dialogue
        if (viewUpdateListener != null) {
            viewUpdateListener.onPowerShutdown(shutdownPlants, unsatisfiedCount, budgetDeficit);
        }
    }

    /**
     * Traite des événements aléatoires (croissance de la ville, nouvelles
     * résidences)
     */
    private void processRandomEvents() {
        // Tous les 3 cycles, de nouvelles résidences apparaissent avec 70% de chance
        if (this.state.getCurrentCycle() % 3 == 0 && RandomUtils.chance(0.7)) {
            // Créer entre 1 et 3 résidences
            int nombreResidences = RandomUtils.randomBetween(1, 3);
            
            for (int i = 0; i < nombreResidences; i++) {
                // Niveau aléatoire pour chaque résidence
                ResidenceLevel randomLevel = ResidenceLevel.values()[RandomUtils.randomBetween(0, ResidenceLevel.values().length - 1)];
                this.city.buildResidence(randomLevel);
                System.out.println("Nouvelle résidence construite: " + randomLevel);
            }
            
            System.out.println(nombreResidences + " nouvelles résidences ajoutées à la ville !");
        }

        // Événement rare
        if (RandomUtils.chance(0.1)) {
            if (RandomUtils.chance(0.5)) {
                // Bonus : subvention gouvernementale
                double bonus = RandomUtils.randomBetween(500, 1500);
                this.state.addMoney(bonus);
                System.out.println("Subvention gouvernementale: +" + String.format("%.0f$", bonus));
            } else {
                // Malus : taxe environnementale
                double tax = this.city.getTotalPollution() * 0.1;
                this.state.spendMoney(tax);
                System.out.println("Taxe environnementale: -" + String.format("%.0f$", tax));
            }
        }
    }

    /**
     * Démarre le jeu
     */
    public void startGame() {
        this.state.setStatus(GameStatus.RUNNING);
    }

    /**
     * Met le jeu en pause
     */
    public void pauseGame() {
        this.state.pauseGame();
    }

    /**
     * Reprend le jeu
     */
    public void resumeGame() {
        this.state.resumeGame();
    }

    /**
     * Vérifie si le jeu est terminé
     *
     * @return true si le jeu est terminé
     */
    public boolean isGameOver() {
        return this.state.getStatus() == GameStatus.GAME_OVER;
    }

    /**
     * Réinitialise le jeu
     */
    public void resetGame() {
        this.state.reset();
        this.city = new City(this.city.getName());
        this.initializeGame();
    }

    @Override
    public String toString() {
        return String.format("Game: %s\n%s\n%s", name, city, state);
    }
}
