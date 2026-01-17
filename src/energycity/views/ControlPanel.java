/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.views;

import energycity.controllers.GameController;
import energycity.models.PowerPlantType;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSeparator;

/**
 * Panneau de contrôle - Boutons d'actions du joueur
 * Positionné à gauche de la fenêtre
 */

/**
 *
 * @author pasca
 */
public class ControlPanel extends JPanel {
    
    private final GameController controller;
    private final MainView parentView;
    
    /**
     * Constructeur du panneau de contrôle
     * @param controller Contrôleur du jeu
     * @param parentView Vue parente pour rafraîchir l'interface
     */
    public ControlPanel(GameController controller, MainView parentView) {
        this.controller = controller;
        this.parentView = parentView;
        
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(45, 45, 48));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(70, 70, 75), 2),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        setPreferredSize(new Dimension(250, 0));
        
        initializeControls();
    }
    
    /**
     * Initialise tous les boutons de contrôle
     */
    private void initializeControls() {
        addSectionTitle("Contrôle du jeu");
        
        addButton("Pause/Reprendre", new Color(100, 100, 100), e -> {
            if (controller.getGameStatus().name().equals("RUNNING")) {
                controller.pauseGame();
            } else {
                controller.resumeGame();
            }
            parentView.refreshAllPanels();
        });
        
        addButton("Réinitialiser", new Color(100, 100, 100), e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                "Êtes-vous sûr de vouloir réinitialiser le jeu ?",
                "Confirmer la réinitialisation",
                JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                controller.resetGame();
                controller.startGame();
                parentView.refreshAllPanels();
            }
        });
        
        addSeparator();
        addSectionTitle("Construire des centrales");

        addButton("Centrale à charbon", new Color(80, 80, 80), e -> {
            controller.buildPowerPlant(PowerPlantType.COAL);
            parentView.refreshAllPanels();
        });
        
        addButton("Centrale solaire", new Color(255, 193, 7), e -> {
            controller.buildPowerPlant(PowerPlantType.SOLAR);
            parentView.refreshAllPanels();
        });
        
        addButton("Centrale éolienne", new Color(33, 150, 243), e -> {
            controller.buildPowerPlant(PowerPlantType.WIND);
            parentView.refreshAllPanels();
        });
        
        // Espace flexible en bas
        add(Box.createVerticalGlue());
    }
    
    /**
     * Ajoute un titre de section
     */
    private void addSectionTitle(String title) {
        JLabel label = new JLabel(title);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(new Color(255, 255, 255));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(label);
        add(Box.createRigidArea(new Dimension(0, 10)));
    }
    
    /**
     * Ajoute un bouton avec style personnalisé
     */
    private void addButton(String text, Color backgroundColor, java.awt.event.ActionListener action) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBackground(backgroundColor);
        
        // Choisir la couleur du texte selon la luminosité du fond
        // Formule de luminosité perçue : 0.299*R + 0.587*G + 0.114*B
        double luminance = (0.299 * backgroundColor.getRed() + 
                           0.587 * backgroundColor.getGreen() + 
                           0.114 * backgroundColor.getBlue()) / 255.0;
        
        // Si le fond est clair (luminance > 0.5), utiliser du texte noir, sinon blanc
        button.setForeground(luminance > 0.5 ? Color.BLACK : Color.WHITE);
        
        button.setFocusPainted(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(220, 35));
        button.addActionListener(action);
        
        // Effet hover
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor.brighter());
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(backgroundColor);
            }
        });
        
        add(button);
        add(Box.createRigidArea(new Dimension(0, 8)));
    }
    
    /**
     * Ajoute un séparateur visuel
     */
    private void addSeparator() {
        add(Box.createRigidArea(new Dimension(0, 10)));
        JSeparator separator = new JSeparator();
        separator.setMaximumSize(new Dimension(220, 2));
        separator.setForeground(new Color(70, 70, 75));
        add(separator);
        add(Box.createRigidArea(new Dimension(0, 10)));
    }
    
    /**
     * Rafraîchit le panneau de contrôle
     */
    public void refresh() {
        // Le panneau de contrôle est statique, on a pas besoin de le rafraîchir pour l'instant
    }
}