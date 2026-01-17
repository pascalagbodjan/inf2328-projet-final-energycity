package energycity.views;

import energycity.models.PowerPlant;
import java.awt.*;
import java.util.List;
import javax.swing.*;

/**
 * Dialogue d'information lors de l'arrêt de centrales pour fonds insuffisants
 */

/**
 *
 * @author victoire
 */
public class PowerShutdownDialog extends JDialog {
    
    public PowerShutdownDialog(JFrame parent, List<PowerPlant> shutdownPlants, 
                              int unsatisfiedResidences, double budgetDeficit) {
        super(parent, "⚠️ Centrales Arrêtées - Fonds Insuffisants", true);
        
        setupDialog();
        createContent(shutdownPlants, unsatisfiedResidences, budgetDeficit);
    }
    
    private void setupDialog() {
        setSize(500, 450);
        setLocationRelativeTo(getParent());
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(true);
    }
    
    private void createContent(List<PowerPlant> shutdownPlants, 
                              int unsatisfiedResidences, double budgetDeficit) {
        
        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // En-tête avec icône d'alerte
        JPanel headerPanel = createHeaderPanel(budgetDeficit);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Contenu central avec détails
        JPanel contentPanel = createContentPanel(shutdownPlants, unsatisfiedResidences);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Panel des boutons
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JPanel createHeaderPanel(double budgetDeficit) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        // Titre principal
        JLabel titleLabel = new JLabel("🔴 Centrales Électriques Arrêtées");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(Color.RED);
        
        // Sous-titre
        JLabel subtitleLabel = new JLabel(String.format(
            "<html>Budget insuffisant: <b>%.0f$</b> manquants pour maintenir toutes les centrales</html>", 
            budgetDeficit));
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(subtitleLabel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createContentPanel(List<PowerPlant> shutdownPlants, int unsatisfiedResidences) {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        int row = 0;
        
        // Section centrales arrêtées
        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        JLabel shutdownTitle = new JLabel("Centrales arrêtées:");
        shutdownTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        panel.add(shutdownTitle, gbc);
        
        gbc.gridwidth = 1;
        for (PowerPlant plant : shutdownPlants) {
            gbc.gridx = 0; gbc.gridy = row;
            panel.add(new JLabel("  • " + plant.getType().getName() + " niveau " + plant.getLevel()), gbc);
            
            gbc.gridx = 1;
            panel.add(new JLabel(String.format("(%.0f$/cycle)", plant.getTotalCostPerCycle())), gbc);
            row++;
        }
        
        // Espacement
        gbc.gridx = 0; gbc.gridy = row++; gbc.gridwidth = 2;
        panel.add(Box.createVerticalStrut(10), gbc);
        
        // Section impact sur la ville
        gbc.gridwidth = 2;
        JLabel impactTitle = new JLabel("Impact sur la ville:");
        impactTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        panel.add(impactTitle, gbc);
        
        gbc.gridy = row++;
        if (unsatisfiedResidences > 0) {
            JLabel unsatisfiedLabel = new JLabel(String.format(
                "  • %d résidence(s) privée(s) d'électricité", unsatisfiedResidences));
            unsatisfiedLabel.setForeground(new Color(180, 50, 50));
            panel.add(unsatisfiedLabel, gbc);
            
            gbc.gridy = row++;
            JLabel happinessLabel = new JLabel("  • Baisse progressive du bonheur des résidences");
            happinessLabel.setForeground(new Color(180, 50, 50));
            panel.add(happinessLabel, gbc);
        } else {
            gbc.gridy = row++;
            JLabel okLabel = new JLabel("  • Toutes les résidences restent satisfaites");
            okLabel.setForeground(new Color(50, 150, 50));
            panel.add(okLabel, gbc);
        }
        
        // Espacement
        gbc.gridy = row++;
        panel.add(Box.createVerticalStrut(15), gbc);
        
        // Section conseils
        JLabel adviceTitle = new JLabel("Comment résoudre:");
        adviceTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        panel.add(adviceTitle, gbc);
        
        String[] advices = {
            "• Attendez quelques cycles pour accumuler des fonds\n",
            "• Vendez de l'électricité aux résidences pour gagner de l'argent\n", 
            "• Les centrales redémarreront automatiquement quand possible\n",
            "• Construisez des centrales moins chères (solaire/éolien)\n"
        };
        
        for (String advice : advices) {
            gbc.gridy = row++;
            JLabel adviceLabel = new JLabel(advice);
            adviceLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            panel.add(adviceLabel, gbc);
        }
        
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        
        JButton okButton = new JButton("J'ai compris");
        okButton.setBackground(new Color(50, 50, 200));
        okButton.setForeground(Color.WHITE);
        okButton.setFocusPainted(false);
        okButton.addActionListener(e -> dispose());
        
        panel.add(okButton);
        
        return panel;
    }
}