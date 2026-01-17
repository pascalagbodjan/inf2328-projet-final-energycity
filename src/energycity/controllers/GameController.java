/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.controllers;

import energycity.models.City;
import energycity.models.Game;
import energycity.models.GameState;
import energycity.models.GameStatus;
import energycity.models.PowerPlant;
import energycity.models.PowerPlantType;
import energycity.models.Residence;
import energycity.models.ResidenceLevel;
import energycity.views.UpgradeDialog;
import energycity.views.PowerShutdownDialog;
import energycity.views.DialogUtils;
import javax.swing.JFrame;
import java.util.List;

/**
 * Contrôleur principal du jeu - Coordonne toutes les actions Fait le lien entre le modèle (Game) et la vue
 */

/**
 *
 * @author victoire
 */
public class GameController implements Game.ViewUpdateListener {

    private final Game game;
    private final TimeController timeController;
    private final ConstructionController constructionController;
    private JFrame mainWindow; // Référence à la fenêtre principale

    /**
     * Constructeur du contrôleur de jeu
     *
     * @param gameName Nom de la partie
     * @param cityName Nom de la ville
     */
    public GameController(String gameName, String cityName) {
        this.game = new Game(gameName, cityName); // Initialisation du modèle de jeu
        this.timeController = new TimeController(this.game); // Initialisation du contrôleur de temps
        this.constructionController = new ConstructionController(this.game); // Initialisation du contrôleur de construction
        
        // Configuration du listener pour les mises à jour de la vue
        this.game.setViewUpdateListener(this);
    }

    /**
     * Démarre le jeu
     */
    public void startGame() {
        this.game.startGame();
        this.timeController.runLive();
        this.notifyViewUpdate();
    }

    /**
     * Met le jeu en pause
     */
    public void pauseGame() {
        this.game.pauseGame();
        this.notifyViewUpdate();
    }

    /**
     * Reprend le jeu
     */
    public void resumeGame() {
        this.game.resumeGame();
        this.notifyViewUpdate();
    }

    /**
     * Réinitialise le jeu
     */
    public void resetGame() {
        this.game.resetGame();
        this.notifyViewUpdate();
    }

    /**
     * Traite le cycle suivant via le TimeController
     */
    public void processNextCycle() {
        this.timeController.processNextCycle(); // Fait avancer le temps
        this.notifyViewUpdate();
    }

    /**
     * Construit une centrale électrique via le ConstructionController
     *
     * @param type Type de centrale
     * @return true si la construction a réussi
     */
    public boolean buildPowerPlant(PowerPlantType type) {
        double cost = type.getBaseCost();
        boolean success = this.constructionController.buildPowerPlant(type);
        
        if (success) {
            this.notifyViewUpdate();
        } else {
            // Afficher un dialogue d'erreur uniformisé
            if (mainWindow != null) {
                String message = String.format("Impossible de construire la centrale %s", type.getName());
                String details = String.format(
                    "Coût requis: %.0f$\n" +
                    "Fonds disponibles: %.0f$\n" +
                    "Manquant: %.0f$\n\n" +
                    "💡 Conseils:\n" +
                    "• Attendez d'accumuler plus de fonds\n" +
                    "• Vendez de l'électricité aux résidences\n" +
                    "• Choisissez une centrale moins chère",
                    cost, 
                    game.getState().getMoney(), 
                    cost - game.getState().getMoney()
                );
                
                DialogUtils.showErrorDialog(mainWindow, "Fonds Insuffisants", message, details);
            }
        }
        
        return success;
    }

    /**
     * Améliore une centrale existante
     *
     * @param plantIndex Index de la centrale dans la liste
     * @return true si l'amélioration a réussi
     */
    public boolean upgradePowerPlant(int plantIndex) {
        boolean success = this.constructionController.upgradePowerPlant(plantIndex);
        if (success) {
            this.notifyViewUpdate();
        }
        return success;
    }



    /**
     * Construit une nouvelle résidence
     *
     * @param level Niveau de la résidence
     * @return true si la construction a réussi
     */
    public boolean buildResidence(ResidenceLevel level) {
        boolean success = this.constructionController.buildResidence(level);
        if (success) {
            this.notifyViewUpdate();
        }
        return success;
    }
    
    /**
     * Vend de l'électricité à une résidence spécifique
     * @param residence Résidence à servir
     * @param parentComponent Composant parent pour afficher les boîtes de dialogue
     * @return true si la vente a réussi
     */
    public boolean sellElectricityToResidence(Residence residence, java.awt.Component parentComponent) {
        // Vérifier si la résidence peut être servie
        if (residence.isEnergySatisfied()) {
            javax.swing.JOptionPane.showMessageDialog(parentComponent,
                "Cette résidence est déjà satisfaite!",
                "Vente impossible",
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
            return false;
        }
        
        // Vérifier si on a assez de puissance disponible
        double availablePower = this.game.getCity().getAvailablePower();
        if (availablePower < residence.getEnergyDemand()) {
            javax.swing.JOptionPane.showMessageDialog(parentComponent,
                String.format("Pas assez de puissance disponible!\n\n" +
                             "Demande: %.1f kW\n" +
                             "Disponible: %.1f kW\n" +
                             "Manque: %.1f kW\n\n" +
                             "Construisez plus de centrales ou améliorez celles existantes.",
                             residence.getEnergyDemand(), availablePower, 
                             residence.getEnergyDemand() - availablePower),
                "Ressources insuffisantes",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        boolean success = this.game.sellElectricityToResidence(residence);
        if (success) {
            this.notifyViewUpdate();
        }
        return success;
    }
    
    /**
     * Version sans dialogue pour compatibilité
     */
    public boolean sellElectricityToResidence(Residence residence) {
        return this.game.sellElectricityToResidence(residence);
    }
    
    /**
     * Améliore une centrale électrique
     * @param powerPlant Centrale à améliorer
     * @param parentComponent Composant parent pour les boîtes de dialogue
     * @return true si l'amélioration a réussi
     */
    public boolean upgradePowerPlant(PowerPlant powerPlant, java.awt.Component parentComponent) {
        // Vérifier si la centrale peut être améliorée
        if (!powerPlant.canUpgrade()) {
            javax.swing.JOptionPane.showMessageDialog(parentComponent,
                "Cette centrale est déjà au niveau maximum (" + PowerPlant.MAX_LEVEL + ")!",
                "Amélioration impossible",
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
            return false;
        }
        
        // Vérifier si on a assez d'argent
        double upgradeCost = powerPlant.getUpgradeCost();
        if (!this.game.getState().hasEnoughMoney(upgradeCost)) {
            javax.swing.JOptionPane.showMessageDialog(parentComponent,
                String.format("Fonds insuffisants!\n\n" +
                             "Coût: %.0f$\n" +
                             "Disponible: %.2f$\n" +
                             "Manque: %.2f$",
                             upgradeCost, this.game.getState().getMoney(), 
                             upgradeCost - this.game.getState().getMoney()),
                "Argent insuffisant",
                javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        boolean success = this.game.upgradePowerPlant(powerPlant);
        if (success) {
            this.notifyViewUpdate();
        }
        return success;
    }

    // Getters pour accès aux données (pour la vue)
    public Game getGame() {
        return this.game;
    }

    public GameState getGameState() {
        return this.game.getState();
    }

    public City getCity() {
        return this.game.getCity();
    }

    /**
     * Vérifie si le jeu est terminé
     *
     * @return true si game over
     */
    public boolean isGameOver() {
        return this.game.isGameOver();
    }

    /**
     * Obtient le statut actuel du jeu
     *
     * @return Statut du jeu
     */
    public GameStatus getGameStatus() {
        return this.game.getState().getStatus();
    }

    /**
     * Obtient les statistiques de production/demande
     *
     * @return Tableau [production, demande, ratio]
     */
    public double[] getEnergyStats() {
        City city = this.game.getCity();
        double production = city.getTotalProduction();
        double demand = city.getTotalDemand();
        double ratio = city.getEnergyRatio();
        return new double[]{production, demand, ratio};
    }

    /**
     * Obtient les statistiques financières
     *
     * @return Tableau [argent, revenu potentiel, coût maintenance]
     */
    public double[] getFinancialStats() {
        double money = this.game.getState().getMoney();
        double potentialRevenue = this.game.getCity().getTotalPotentialRevenue();
        double maintenance = this.game.getCity().getTotalMaintenanceCost();
        return new double[]{money, potentialRevenue, maintenance};
    }

    /**
     * Afficher des informations dans la console de débogage
     *
     */
    private void notifyViewUpdate() {
        // Nous allons améliorer cela plus tard pour une vraie mise à jour de la vue
        System.out.println("[MISE à JOUR] L'état du jeu a changé - Cycle: " + game.getState().getCurrentCycle());
    }

    /**
     * Définit la fenêtre principale pour les dialogues
     */
    public void setMainWindow(JFrame window) {
        this.mainWindow = window;
    }
    
    /**
     * Ouvre le dialogue d'amélioration pour une centrale
     */
    public void openUpgradeDialog(PowerPlant powerPlant) {
        if (mainWindow != null) {
            // Mettre le jeu en pause pendant le dialogue
            boolean wasPaused = game.getState().getStatus() == GameStatus.PAUSED;
            if (!wasPaused) {
                pauseGame();
            }
            
            // Créer et afficher le dialogue
            UpgradeDialog dialog = new UpgradeDialog(mainWindow, powerPlant, this);
            dialog.setVisible(true);
            
            // Reprendre le jeu si il n'était pas en pause avant
            if (!wasPaused && game.getState().getStatus() == GameStatus.PAUSED) {
                resumeGame();
            }
        }
    }
    
    /**
     * Implémentation du listener pour afficher le dialogue d'arrêt des centrales
     */
    @Override
    public void onPowerShutdown(List<PowerPlant> shutdownPlants, int unsatisfiedResidences, double budgetDeficit) {
        if (mainWindow != null) {
            // Mettre le jeu en pause pendant le dialogue
            boolean wasPaused = game.getState().getStatus() == GameStatus.PAUSED;
            if (!wasPaused) {
                pauseGame();
            }
            
            // Afficher le dialogue d'information
            javax.swing.SwingUtilities.invokeLater(() -> {
                PowerShutdownDialog dialog = new PowerShutdownDialog(
                    mainWindow, shutdownPlants, unsatisfiedResidences, budgetDeficit);
                dialog.setVisible(true);
                
                // Reprendre le jeu si il n'était pas en pause avant
                if (!wasPaused) {
                    resumeGame();
                }
            });
        }
    }
}
