/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.controllers;

import energycity.models.Constants;
import energycity.models.Game;
import energycity.models.GameStatus;
import javax.swing.Timer;

/**
 * Contrôleur gérant le temps et les cycles du jeu
 * Responsable de faire avancer le temps et de déclencher les événements
 * cycliques
 */

/**
 *
 * @author victoire
 */
public class TimeController {

    private final Game game;
    private Timer liveTimer; // Timer pour le mode automatique

    /**
     * Constructeur du contrôleur de temps
     * 
     * @param game Instance du jeu à contrôler
     */
    public TimeController(Game game) {
        this.game = game;
    }

    /**
     * Traite le cycle suivant du jeu
     * Appelle la méthode processCycle() du modèle
     */
    public void processNextCycle() {
        if (this.game.getState().getStatus() == GameStatus.RUNNING) {
            this.game.processCycle();
        }
    }

    /**
     * Démarre le mode "live" où les cycles avancent automatiquement
     * Utilise un Timer pour déclencher les cycles à intervalles réguliers (10 secondes soit une semaine)
     */
    public void runLive() {
        // Arrêter l'ancien timer s'il existe
        if (liveTimer != null && liveTimer.isRunning()) {
            liveTimer.stop();
        }
        
        // Créer et démarrer le nouveau timer
        liveTimer = new Timer(Constants.CYCLES_DURATION, e -> {
            processNextCycle();
        });
        liveTimer.start();
    }
    
    /**
     * Arrête le timer automatique
     */
    public void stop() {
        if (liveTimer != null) {
            liveTimer.stop();
        }
    }

    /**
     * Obtient le numéro du cycle actuel
     * 
     * @return Numéro du cycle
     */
    public int getCurrentCycle() {
        return this.game.getState().getCurrentCycle();
    }


}
