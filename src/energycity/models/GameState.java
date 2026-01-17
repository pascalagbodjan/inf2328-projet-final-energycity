/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.models;

/**
 * Classe représentant l'état du jeu
 * Contient toutes les données liées à la progression et au statut de la partie
 * Le bonheur est calculé en fonction des bonheurs des résidences dans la ville
 */

/**
 *
 * @author pasca
 */
public class GameState {
    private double money;
    private int currentCycle;
    private GameStatus status;
    
    /**
     * Constructeur créant un état de jeu initial
     */
    public GameState() {
        this.money = Constants.INITIAL_MONEY;
        this.currentCycle = 0;
        this.status = GameStatus.RUNNING;
    }
    
    /**
     * Constructeur avec valeurs personnalisées
     * @param money Argent initial
     * @param currentCycle Cycle initial
     * @param status Statut initial
     */
    public GameState(double money, int currentCycle, GameStatus status) {
        this.money = money;
        this.currentCycle = currentCycle;
        this.status = status;
    }
    
    // Getters et Setters
    
    public double getMoney() {
        return this.money;
    }
    
    public void setMoney(double money) {
        this.money = money;
    }
    
    public int getCurrentCycle() {
        return this.currentCycle;
    }
    
    public void setCurrentCycle(int currentCycle) {
        this.currentCycle = currentCycle;
    }
    
    public GameStatus getStatus() {
        return this.status;
    }
    
    public void setStatus(GameStatus status) {
        this.status = status;
    }
    
    // Méthodes utilitaires
    
    /**
     * Ajoute de l'argent au budget
     * @param amount Montant à ajouter
     */
    public void addMoney(double amount) {
        this.money += amount;
    }
    
    /**
     * Retire de l'argent du budget
     * @param amount Montant à retirer
     * @return true si l'opération a réussi, false si pas assez d'argent
     */
    public boolean spendMoney(double amount) {
        if (this.money >= amount) {
            this.money -= amount;
            return true;
        }
        return false;
    }
    
    /**
     * Vérifie si le joueur a assez d'argent
     * @param amount Montant à vérifier
     * @return true si le joueur a assez d'argent
     */
    public boolean hasEnoughMoney(double amount) {
        return this.money >= amount;
    }
    
    /**
     * Passe au cycle suivant
     */
    public void nextCycle() {
        this.currentCycle++;
    }
    
    /**
     * Vérifie si le jeu est terminé
     * @param globalHappiness Bonheur global de la ville
     * @return true si le bonheur est en dessous du seuil minimum
     */
    public boolean isGameOver(double globalHappiness) {
        return globalHappiness < Constants.MIN_HAPPINESS_THRESHOLD;
    }
    
    /**
     * Termine le jeu
     */
    public void endGame() {
        this.status = GameStatus.GAME_OVER;
    }
    
    /**
     * Met le jeu en pause
     */
    public void pauseGame() {
        if (this.status == GameStatus.RUNNING) {
            this.status = GameStatus.PAUSED;
        }
    }
    
    /**
     * Reprend le jeu
     */
    public void resumeGame() {
        if (this.status == GameStatus.PAUSED) {
            this.status = GameStatus.RUNNING;
        }
    }
    
    /**
     * Réinitialise l'état du jeu aux valeurs initiales
     */
    public void reset() {
        this.money = Constants.INITIAL_MONEY;
        this.currentCycle = 0;
        this.status = GameStatus.RUNNING;
    }
    
    @Override
    public String toString() {
        return String.format("GameState [Cycle: %d | Money: %.2f$ | Status: %s]",
                this.currentCycle, this.money, this.status);
    }
}
