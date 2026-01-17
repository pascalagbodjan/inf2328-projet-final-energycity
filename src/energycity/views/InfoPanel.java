/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.views;

import energycity.controllers.GameController;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

/**
 * Panneau d'informations détaillées
 * Affiche des statistiques et informations complémentaires
 * Positionné à droite de la fenêtre
 */

/**
 *
 * @author pasca
 */
public class InfoPanel extends JPanel {
    
    private final GameController controller;
    private JTextArea infoTextArea;
    
    /**
     * Constructeur du panneau d'informations
     * @param controller Contrôleur du jeu
     */
    public InfoPanel(GameController controller) {
        this.controller = controller;
        
        setLayout(new BorderLayout(5, 5));
        setBackground(new Color(45, 45, 48));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(70, 70, 75), 2),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        setPreferredSize(new Dimension(280, 0));
        
        initializeComponents();
        refresh();
    }
    
    /**
     * Initialise les composants du panneau
     */
    private void initializeComponents() {
        // Titre
        JLabel titleLabel = new JLabel("Informations de la ville");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);
        
        // Zone de texte pour les informations
        infoTextArea = new JTextArea();
        infoTextArea.setEditable(false);
        infoTextArea.setFont(new Font("Consolas", Font.PLAIN, 11));
        infoTextArea.setBackground(new Color(35, 35, 40));
        infoTextArea.setForeground(Color.WHITE);
        infoTextArea.setMargin(new Insets(10, 10, 10, 10));
        
        JScrollPane scrollPane = new JScrollPane(infoTextArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(70, 70, 75)));
        add(scrollPane, BorderLayout.CENTER);
    }
    
    /**
     * Rafraîchit les informations affichées
     */
    public void refresh() {
        StringBuilder info = new StringBuilder();
        
        // Informations générales
        info.append("=== INFOS GÉNÉRALES ===\n");
        info.append(String.format("Ville: %s\n", controller.getCity().getName()));
        info.append(String.format("Cycle: %d (semaines)\n", controller.getGameState().getCurrentCycle()));
        info.append(String.format("Statut: %s\n", controller.getGameStatus()));
        info.append("\n");
        
        // Finances
        double[] financialStats = controller.getFinancialStats();
        double maintenanceCost = controller.getCity().getTotalMaintenanceCost();
        double operationCost = controller.getCity().getTotalOperationCost();
        double totalCosts = maintenanceCost + operationCost;
        
        info.append("=== FINANCES ===\n");
        info.append(String.format("Argent: %.2f$\n", financialStats[0]));
        info.append(String.format("Revenu potentiel: %.2f$/cycle\n", financialStats[1]));
        info.append(String.format("Maintenance: %.2f$/cycle\n", maintenanceCost));
        info.append(String.format("Exploitation: %.2f$/cycle\n", operationCost));
        info.append(String.format("Coûts totaux: %.2f$/cycle\n", totalCosts));
        info.append(String.format("Profit net: %.2f$/cycle\n", financialStats[1] - totalCosts));
        info.append("\n");
        
        // Énergie (nouveau système continu)
        info.append("=== ÉNERGIE ===\n");
        double totalProduction = controller.getCity().getTotalProductionCapacity();
        double currentConsumption = controller.getCity().getCurrentConsumption();
        double availablePower = controller.getCity().getAvailablePower();
        double satisfactionRate = controller.getCity().getSatisfactionPercentage();
        
        info.append(String.format("Production totale: %.1f kW\n", totalProduction));
        info.append(String.format("Consommation actuelle: %.1f kW\n", currentConsumption));
        info.append(String.format("Puissance disponible: %.1f kW\n", availablePower));
        info.append(String.format("Taux d'utilisation: %.1f%%\n", (currentConsumption / totalProduction) * 100));
        info.append(String.format("Satisfaction électrique: %.1f%%\n", satisfactionRate));
        
        // Indicateur visuel de la charge
        info.append(getEnergyLoadBar(currentConsumption, totalProduction));
        
        if (availablePower < 50) {
            info.append("\n⚠ Capacité faible!\n");
        } else if (availablePower > totalProduction * 0.7) {
            info.append("\n✓ Capacité excellente\n");
        } else {
            info.append("\n✓ Capacité suffisante\n");
        }
        info.append("\n");
        
        // Bâtiments
        info.append("=== BÂTIMENTS ===\n");
        info.append(String.format("Centrales: %d\n", controller.getCity().getPowerPlants().size()));
        info.append(String.format("Résidences: %d\n", controller.getCity().getResidences().size()));
        info.append(String.format("Satisfaites: %d\n", controller.getCity().getSatisfiedResidencesCount()));
        info.append("\n");
        
        // Bonheur
        double happiness = controller.getCity().getGlobalHappiness();
        info.append("=== BONHEUR ===\n");
        info.append(String.format("Global: %.1f%%\n", happiness));
        info.append(getHappinessBar(happiness)).append("\n");
        if (happiness < 30) {
            info.append("Attention: Très bas!\n");
        } else if (happiness < 60) {
            info.append("Statut: Modéré\n");
        } else {
            info.append("Statut: Bon\n");
        }
        info.append("\n");
        
        // Pollution
        double pollution = controller.getCity().getTotalPollution();
        info.append("=== POLLUTION ===\n");
        info.append(String.format("Total: %.1f\n", pollution));
        if (pollution > 500) {
            info.append("Niveau: Élevé ⚠\n");
        } else if (pollution > 200) {
            info.append("Niveau: Moyen\n");
        } else {
            info.append("Niveau: Faible ✓\n");
        }
        info.append("\n");
        
        // Conseils
        info.append("=== CONSEILS ===\n");
        if (availablePower < 100) {
            info.append("• Construisez plus de centrales!\n");
        }
        if (satisfactionRate < 70) {
            info.append("• Fournissez l'électricité aux résidences!\n");
        }
        if (happiness < 40) {
            info.append("• Améliorez la satisfaction électrique!\n");
        }
        if (financialStats[0] < 1000) {
            info.append("• Peu d'argent disponible!\n");
        }
        if ((currentConsumption / totalProduction) > 0.9) {
            info.append("• Réseau électrique saturé!\n");
        }
        
        infoTextArea.setText(info.toString());
        infoTextArea.setCaretPosition(0);
    }
    
    /**
     * Génère une barre de progression pour le bonheur
     */
    private String getHappinessBar(double happiness) {
        int barLength = 20;
        int filled = (int) (happiness / 100.0 * barLength);
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < barLength; i++) {
            if (i < filled) {
                bar.append("█");
            } else {
                bar.append("░");
            }
        }
        bar.append("]");
        return bar.toString();
    }
    
    /**
     * Génère une barre de charge énergétique
     */
    private String getEnergyLoadBar(double consumption, double production) {
        if (production == 0) return "[░░░░░░░░░░░░░░░░░░░░] 0%";
        
        double loadRatio = consumption / production;
        int barLength = 20;
        int filled = (int) (loadRatio * barLength);
        
        StringBuilder bar = new StringBuilder("Charge: [");
        for (int i = 0; i < barLength; i++) {
            if (i < filled) {
                if (loadRatio > 0.9) {
                    bar.append("▓");
                } else if (loadRatio > 0.7) {
                    bar.append("▒");
                } else {
                    bar.append("░");
                }
            } else {
                bar.append(" ");
            }
        }
        bar.append(String.format("] %.1f%%\n", loadRatio * 100));
        return bar.toString();
    }
}
