package energycity.views;

import energycity.controllers.GameController;
import energycity.models.Constants;
import energycity.models.PowerPlant;
import javax.swing.*;
import java.awt.*;

/**
 * Dialogue d'amélioration des centrales électriques
 */

/**
 *
 * @author victoire
 */
public class UpgradeDialog extends JDialog {
    private final PowerPlant powerPlant;
    private final GameController gameController;
    
    public UpgradeDialog(JFrame parent, PowerPlant powerPlant, GameController gameController) {
        super(parent, "Améliorer la centrale", true);
        this.powerPlant = powerPlant;
        this.gameController = gameController;
        
        initializeComponents();
        setupLayout();
        setupDialog();
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        setSize(450, 400);
        setLocationRelativeTo(getParent());
        setResizable(true); // Permettre le redimensionnement
        
        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Titre
        JLabel titleLabel = new JLabel("Centrale " + powerPlant.getType().getName(), JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Informations centrales
        JPanel infoPanel = createInfoPanel();
        mainPanel.add(infoPanel, BorderLayout.CENTER);
        
        // Boutons
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Niveau actuel
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Niveau actuel:"), gbc);
        gbc.gridx = 1;
        panel.add(new JLabel(powerPlant.getLevel() + "/" + PowerPlant.MAX_LEVEL), gbc);
        
        // Production actuelle
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Production:"), gbc);
        gbc.gridx = 1;
        panel.add(new JLabel(String.format("%.0f kW", powerPlant.getProduction())), gbc);
        
        // Coût de maintenance
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Maintenance:"), gbc);
        gbc.gridx = 1;
        panel.add(new JLabel(String.format("%.0f$/cycle", powerPlant.getMaintenanceCost())), gbc);
        
        // Coût d'exploitation
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Exploitation:"), gbc);
        gbc.gridx = 1;
        panel.add(new JLabel(String.format("%.0f$/cycle", powerPlant.getOperationCost())), gbc);
        
        // Si l'amélioration est possible, montrer les nouvelles valeurs
        if (powerPlant.canUpgrade()) {
            // Séparateur
            gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
            JSeparator separator = new JSeparator();
            panel.add(separator, gbc);
            
            gbc.gridwidth = 1;
            
            // Titre amélioration
            gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
            JLabel upgradeLabel = new JLabel("Après amélioration au niveau " + (powerPlant.getLevel() + 1) + ":");
            upgradeLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            panel.add(upgradeLabel, gbc);
            
            gbc.gridwidth = 1;
            
            // Nouvelle production
            double newProduction = powerPlant.getProduction() * Constants.PRODUCTION_MULTIPLIER;
            gbc.gridx = 0; gbc.gridy = 6;
            panel.add(new JLabel("Nouvelle production:"), gbc);
            gbc.gridx = 1;
            panel.add(new JLabel(String.format("%.0f kW (+%.0f)", newProduction, newProduction - powerPlant.getProduction())), gbc);
            
            // Coût d'amélioration
            double upgradeCost = powerPlant.getUpgradeCost();
            gbc.gridx = 0; gbc.gridy = 7;
            panel.add(new JLabel("Coût d'amélioration:"), gbc);
            gbc.gridx = 1;
            JLabel costLabel = new JLabel(String.format("%.0f$", upgradeCost));
            
            // Vérifier si on a assez d'argent
            if (gameController.getGameState().getMoney() < upgradeCost) {
                costLabel.setForeground(Color.RED);
                costLabel.setText(costLabel.getText() + " (Insuffisant!)");
            } else {
                costLabel.setForeground(new Color(0, 120, 0));
            }
            panel.add(costLabel, gbc);
        } else {
            // Niveau maximum atteint
            gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
            JLabel maxLabel = new JLabel("Niveau maximum atteint!");
            maxLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            maxLabel.setForeground(Color.BLUE);
            panel.add(maxLabel, gbc);
        }
        
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        
        // Bouton Annuler
        JButton cancelButton = new JButton("Annuler");
        cancelButton.addActionListener(e -> dispose());
        panel.add(cancelButton);
        
        // Bouton Améliorer (seulement si possible)
        if (powerPlant.canUpgrade()) {
            double upgradeCost = powerPlant.getUpgradeCost();
            JButton upgradeButton = new JButton(String.format("Améliorer au niveau %d (%.0f$)", 
                                                               (powerPlant.getLevel() + 1), upgradeCost));
            upgradeButton.setBackground(new Color(0, 150, 0));
            upgradeButton.setForeground(Color.WHITE);
            upgradeButton.setFocusPainted(false);
            
            // Désactiver si pas assez d'argent
            if (gameController.getGameState().getMoney() < upgradeCost) {
                upgradeButton.setEnabled(false);
                upgradeButton.setText(String.format("Fonds insuffisants (%.0f$)", upgradeCost));
                upgradeButton.setBackground(Color.GRAY);
            }
            
            upgradeButton.addActionListener(e -> {
                // Trouver l'index de la centrale pour l'améliorer
                int plantIndex = gameController.getCity().getPowerPlants().indexOf(powerPlant);
                if (plantIndex != -1) {
                    boolean success = gameController.upgradePowerPlant(plantIndex);
                    if (success) {
                        dispose(); // Fermer le dialogue si l'amélioration réussit
                    }
                }
            });
            
            panel.add(upgradeButton);
        }
        
        return panel;
    }
    
    private void setupLayout() {
        // Configuration du dialogue modal
    }
    
    private void setupDialog() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setResizable(false);
    }
}