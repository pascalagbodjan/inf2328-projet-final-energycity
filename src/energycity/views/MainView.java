/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.views;

import energycity.controllers.GameController;
import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.Timer;

/**
 * Fenêtre principale du jeu et Contient tous les panneaux de l'interface
 */

/**
 *
 * @author victoire
 */
public class MainView extends JFrame {
    
    private final GameController controller;
    
    // Panneaux de l'interface
    private CityView cityView;
    private ControlPanel controlPanel;
    private InfoPanel infoPanel;
    
    /**
     * Constructeur de la vue principale
     * @param controller Contrôleur du jeu
     */
    public MainView(GameController controller) {
        this.controller = controller;
        
        // Définir cette fenêtre comme fenêtre principale pour les dialogues
        controller.setMainWindow(this);
        
        // Configuration de la fenêtre
        setTitle("Lomé - Énergie Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null); // Centre la fenêtre
        
        // Initialise l'interface
        initializeComponents();
        layoutComponents();
        
        // Timer pour rafraîchir l'interface toutes les 500ms
        Timer refreshTimer = new Timer(500, e -> refreshAllPanels());
        refreshTimer.start();
        
        // Refresh initial pour afficher l'état de départ
        refreshAllPanels();
    }
    
    /**
     * Initialise tous les composants de l'interface
     */
    private void initializeComponents() {
        cityView = new CityView(controller);
        controlPanel = new ControlPanel(controller, this);
        infoPanel = new InfoPanel(controller);
    }
    
    /**
     * Organise les composants dans la fenêtre
     */
    private void layoutComponents() {
        setLayout(new BorderLayout(10, 10));
        
        // Centre: Vue de la ville
        add(cityView, BorderLayout.CENTER);
        
        // Panneau gauche: Contrôles
        add(controlPanel, BorderLayout.WEST);
        
        // Panneau droit: Informations détaillées
        add(infoPanel, BorderLayout.EAST);
        
        // Petite marge autour de la fenêtre
        ((JComponent) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }
    
    /**
     * Rafraîchit tous les panneaux de l'interface
     */
    public void refreshAllPanels() {
        cityView.refresh();
        controlPanel.refresh();
        infoPanel.refresh();
        
        // Vérifie si le jeu est terminé
        if (controller.isGameOver()) {
            showGameOverDialog();
        }
    }
    
    /**
     * Affiche un dialogue de fin de jeu
     */
    private void showGameOverDialog() {
        int option = JOptionPane.showConfirmDialog(
            this,
            "Fin de Partie ! Le bonheur est tombé trop bas.\n" +
            "Cycle final : " + controller.getGameState().getCurrentCycle() + "\n" +
            "Argent final : " + String.format("%.2f$", controller.getGameState().getMoney()) + "\n\n" +
            "Voulez-vous commencer une nouvelle partie ?",
            "Fin de Partie",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.INFORMATION_MESSAGE
        );
        
        if (option == JOptionPane.YES_OPTION) {
            controller.resetGame();
            controller.startGame();
            refreshAllPanels();
        } else {
            System.exit(0);
        }
    }
}

