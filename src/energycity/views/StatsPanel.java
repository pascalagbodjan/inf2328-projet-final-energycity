/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.views;

import energycity.controllers.GameController;
import energycity.models.GameState;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Panneau affichant les statistiques principales du jeu
 * Positionné en haut de la fenêtre
 */

/**
 *
 * @author victoire
 */
public class StatsPanel extends JPanel {
    
    private final GameController controller;
    
    // Labels pour afficher les stats
    private JLabel cycleLabel;
    private JLabel moneyLabel;
    private JLabel happinessLabel;
    private JLabel productionLabel;
    private JLabel demandLabel;
    private JLabel statusLabel;
    
    /**
     * Constructeur du panneau de statistiques
     * @param controller Contrôleur du jeu
     */
    public StatsPanel(GameController controller) {
        this.controller = controller;
        
        setLayout(new GridLayout(2, 3, 15, 5));
        setBackground(new Color(45, 45, 48));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(70, 70, 75), 2),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        setPreferredSize(new Dimension(0, 100));
        
        initializeLabels();
        refresh();
    }
    
    /**
     * Initialise tous les labels de statistiques
     */
    private void initializeLabels() {
        cycleLabel = createStyledLabel("Cycle: 0", new Color(100, 200, 255));
        moneyLabel = createStyledLabel("Money: $0", new Color(100, 255, 100));
        happinessLabel = createStyledLabel("Happiness: 0%", new Color(255, 200, 100));
        productionLabel = createStyledLabel("Production: 0 kW", new Color(150, 255, 150));
        demandLabel = createStyledLabel("Demand: 0 kW", new Color(255, 150, 150));
        statusLabel = createStyledLabel("Status: RUNNING", new Color(255, 255, 100));
        
        add(cycleLabel);
        add(moneyLabel);
        add(happinessLabel);
        add(productionLabel);
        add(demandLabel);
        add(statusLabel);
    }
    
    private JLabel createStyledLabel(String text, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(color);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        return label;
    }
    
    /**
     * Rafraîchit l'affichage des statistiques
     */
    public void refresh() {
        GameState state = controller.getGameState();
        double[] energyStats = controller.getEnergyStats();
        
        cycleLabel.setText("Cycle: " + state.getCurrentCycle());
        moneyLabel.setText(String.format("Argent: %.2f$", state.getMoney()));
        
        // Couleur du bonheur selon le niveau
        double happiness = controller.getCity().getGlobalHappiness();
        happinessLabel.setText(String.format("Bonheur: %.1f%%", happiness));
        if (happiness < 30) {
            happinessLabel.setForeground(new Color(255, 100, 100));
        } else if (happiness < 60) {
            happinessLabel.setForeground(new Color(255, 200, 100));
        } else {
            happinessLabel.setForeground(new Color(100, 255, 100));
        }
        
        productionLabel.setText(String.format("Production: %.1f kW", energyStats[0]));
        demandLabel.setText(String.format("Demande: %.1f kW", energyStats[1]));
        
        // Couleur du statut
        statusLabel.setText("Statut: " + state.getStatus());
        switch (state.getStatus()) {
            case RUNNING:
                statusLabel.setForeground(new Color(100, 255, 100));
                break;
            case PAUSED:
                statusLabel.setForeground(new Color(255, 200, 100));
                break;
            case GAME_OVER:
                statusLabel.setForeground(new Color(255, 100, 100));
                break;
        }
    }
}

