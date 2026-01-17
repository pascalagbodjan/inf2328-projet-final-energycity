/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.views;

import energycity.controllers.GameController;
import energycity.models.PowerPlant;
import energycity.models.PowerPlantType;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

/**
 * Composant Swing représentant une centrale électrique
 */

/**
 *
 * @author victoire
 */
public class PowerPlantComponent extends JPanel {
    private PowerPlant powerPlant;
    private JLabel levelLabel;
    private JLabel productionLabel;
    private GameController gameController;
    
    public PowerPlantComponent(PowerPlant powerPlant) {
        this(powerPlant, null);
    }
    
    public PowerPlantComponent(PowerPlant powerPlant, GameController gameController) {
        this.powerPlant = powerPlant;
        this.gameController = gameController;
        
        // Configuration du panel
        setLayout(new BorderLayout());
        updateVisualState(); // Couleur basée sur l'état actif
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createRaisedBevelBorder(),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        
        // Taille dynamique basée sur le niveau de la centrale (plus large)
        int width = 80 + powerPlant.getLevel() * 12;
        int height = 50 + powerPlant.getLevel() * 6;
        setPreferredSize(new Dimension(width, height));
        setMinimumSize(new Dimension(width, height));
        
        // Icône de la centrale
        JLabel iconLabel = new JLabel(getPowerPlantIcon(powerPlant.getType()));
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(iconLabel, BorderLayout.WEST);
        
        // Informations de la centrale
        JPanel infoPanel = new JPanel(new GridLayout(2, 1));
        infoPanel.setOpaque(false);
        
        levelLabel = new JLabel("Niveau " + powerPlant.getLevel());
        levelLabel.setFont(new Font("Segoe UI", Font.BOLD, 11)); 
        levelLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        productionLabel = new JLabel(String.format("%.0f kW", powerPlant.getProduction()));
        productionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10)); 
        productionLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        infoPanel.add(levelLabel);
        infoPanel.add(productionLabel);
        
        add(infoPanel, BorderLayout.CENTER);
        
        // Ajout des effets de survol
        setupHoverEffect();
        
        // Tooltip
        setToolTip();
    }
    
    /**
     * Configure les effets de survol de la souris et les clics
     */
    private void setupHoverEffect() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (powerPlant.isActive()) {
                    setBackground(getPowerPlantColor(powerPlant.getType()).brighter());
                } else {
                    setBackground(new Color(100, 100, 100, 150));
                }
                setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
                repaint();
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                updateVisualState(); // Retourner à l'état normal
                setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
                repaint();
            }
            
            @Override
            public void mouseClicked(MouseEvent e) {
                // Ouvrir le dialogue d'amélioration
                if (gameController != null) {
                    gameController.openUpgradeDialog(powerPlant);
                }
            }
        });
    }
    
    /**
     * Met à jour les informations de la centrale après amélioration
     */
    public void updateInfo() {
        levelLabel.setText("Niveau " + powerPlant.getLevel());
        productionLabel.setText(String.format("%.0f kW", powerPlant.getProduction()));
        
        // Mettre à jour la taille selon le nouveau niveau
        int width = 80 + powerPlant.getLevel() * 12;
        int height = 50 + powerPlant.getLevel() * 6;
        setPreferredSize(new Dimension(width, height));
        setMinimumSize(new Dimension(width, height));
        
        // Mettre à jour le tooltip
        setToolTip();
        
        // Mettre à jour l'état visuel
        updateVisualState();
        
        // Mettre à jour l'affichage
        revalidate();
        repaint();
    }
    
    public void setGameController(GameController gameController) {
        this.gameController = gameController;
    }
    
    /**
     * Met à jour l'état visuel de la centrale
     */
    private void updateVisualState() {
        Color baseColor = getPowerPlantColor(powerPlant.getType());
        
        if (powerPlant.isActive()) {
            setBackground(baseColor);
            setOpaque(true);
        } else {
            // Centrale arrêtée: gris foncé avec opacité réduite
            Color inactiveColor = new Color(80, 80, 80, 150);
            setBackground(inactiveColor);
            setOpaque(true);
        }
    }
    
    /**
     * Configure le tooltip avec les informations détaillées
     */
    private void setToolTip() {
        StringBuilder tooltip = new StringBuilder("<html>");
        tooltip.append("<b>").append(powerPlant.getType().getName()).append("</b><br>");
        tooltip.append("Niveau: ").append(powerPlant.getLevel()).append("/").append(PowerPlant.MAX_LEVEL).append("<br>");
        tooltip.append("Production: ").append(String.format("%.1f kW", powerPlant.getProduction())).append("<br>");
        
        if (!powerPlant.isActive()) {
            tooltip.append("<br><b style='color:red;'>🔴 CENTRALE ARRÊTÉE</b><br>");
            tooltip.append("<i>Fonds insuffisants pour les coûts d'exploitation</i><br>");
        }
        
        tooltip.append("Maintenance: ").append(String.format("%.1f$/cycle", powerPlant.getMaintenanceCost())).append("<br>");
        tooltip.append("Exploitation: ").append(String.format("%.1f$/cycle", powerPlant.getOperationCost())).append("<br>");
        
        if (powerPlant.canUpgrade()) {
            tooltip.append("<br><b>Cliquez pour améliorer</b>");
        } else {
            tooltip.append("<br><i>Niveau maximum atteint</i>");
        }
        
        tooltip.append("</html>");
        setToolTipText(tooltip.toString());
    }
    
    private Color getPowerPlantColor(PowerPlantType type) {
        switch (type) {
            case COAL:
                return new Color(64, 64, 64); // Gris foncé pour le charbon
            case SOLAR:
                return new Color(255, 215, 0); // Doré pour le solaire
            case WIND:
                return new Color(135, 206, 235); // Bleu ciel pour l'éolien
            default:
                return new Color(128, 128, 128); // Gris par défaut
        }
    }
    
    private Icon getPowerPlantIcon(PowerPlantType type) {
        switch (type) {
            case COAL:
                return createCoalIcon();
            case SOLAR:
                return createSolarIcon();
            case WIND:
                return createWindIcon();
            default:
                return createGenericIcon();
        }
    }
    
    private Icon createCoalIcon() {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Cheminée
                g2.setColor(new Color(80, 80, 80));
                g2.fillRect(x + 8, y + 2, 4, 12);
                g2.fillRect(x + 14, y + 4, 3, 10);
                
                // Fumée
                g2.setColor(new Color(128, 128, 128, 150));
                g2.fillOval(x + 7, y + 0, 3, 3);
                g2.fillOval(x + 11, y + 1, 2, 2);
                g2.fillOval(x + 15, y + 2, 2, 2);
                
                // Bâtiment principal
                g2.setColor(new Color(100, 100, 100));
                g2.fillRect(x + 2, y + 8, 16, 12);
                
                g2.dispose();
            }
            
            @Override
            public int getIconWidth() { return 20; }
            
            @Override
            public int getIconHeight() { return 20; }
        };
    }
    
    private Icon createSolarIcon() {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2.setColor(new Color(25, 25, 112));
                g2.fillRect(x + 3, y + 6, 14, 10);
                
                g2.setColor(new Color(200, 200, 200));
                for (int i = 0; i < 3; i++) {
                    g2.drawLine(x + 3, y + 8 + i * 3, x + 17, y + 8 + i * 3);
                    g2.drawLine(x + 6 + i * 3, y + 6, x + 6 + i * 3, y + 16);
                }
                
                g2.setColor(new Color(128, 128, 128));
                g2.drawLine(x + 10, y + 16, x + 8, y + 20);
                g2.drawLine(x + 10, y + 16, x + 12, y + 20);
                
                g2.dispose();
            }
            
            @Override
            public int getIconWidth() { return 20; }
            
            @Override
            public int getIconHeight() { return 20; }
        };
    }
    
    private Icon createWindIcon() {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                g2.setColor(new Color(192, 192, 192));
                g2.fillRect(x + 9, y + 8, 2, 12);
                
                g2.setColor(new Color(220, 220, 220));
                g2.fillOval(x + 7, y + 6, 6, 4);
                
                g2.setColor(Color.WHITE);
                g2.drawLine(x + 10, y + 8, x + 6, y + 3);
                g2.drawLine(x + 10, y + 8, x + 14, y + 4);
                g2.drawLine(x + 10, y + 8, x + 10, y + 12);
                
                g2.dispose();
            }
            
            @Override
            public int getIconWidth() { return 20; }
            
            @Override
            public int getIconHeight() { return 20; }
        };
    }
    
    private Icon createGenericIcon() {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(new Color(128, 128, 128));
                g2.fillRect(x + 5, y + 5, 10, 10);
                g2.dispose();
            }
            
            @Override
            public int getIconWidth() { return 20; }
            
            @Override
            public int getIconHeight() { return 20; }
        };
    }
    
    public PowerPlant getPowerPlant() {
        return powerPlant;
    }
}