/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.views;

import energycity.models.Residence;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

/**
 * Composant Swing représentant une résidence
 */

/**
 *
 * @author victoire
 */
public class ResidenceComponent extends JPanel {
    
    private final Residence residence;
    private final JLabel iconLabel;
    private final JLabel levelLabel;
    private JButton serviceButton;
    
    /**
     * Constructeur du composant résidence
     * @param residence Modèle de la résidence
     */
    public ResidenceComponent(Residence residence) {
        this.residence = residence;
        
        // Configuration du panel
        setLayout(new BorderLayout());
        updateAppearance();
        
        int size = 45 + residence.getLevel().getLevel() * 8;
        setPreferredSize(new Dimension(size, size));
        setMinimumSize(new Dimension(size, size));
        
        // Panel central pour l'icône et le bouton de service
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setOpaque(false);
        
        // Icône de la résidence
        iconLabel = new JLabel(createHouseIcon());
        iconLabel.setHorizontalAlignment(SwingConstants.CENTER);
        centerPanel.add(iconLabel, BorderLayout.CENTER);
        
        // Bouton de service (seulement si la résidence n'est pas satisfaite)
        if (!residence.isEnergySatisfied()) {
            createServiceButton();
            centerPanel.add(serviceButton, BorderLayout.SOUTH);
        }
        
        add(centerPanel, BorderLayout.CENTER);
        
        // Niveau en bas
        levelLabel = new JLabel("Niv. " + residence.getLevel().getLevel());
        levelLabel.setFont(new Font("Segoe UI", Font.BOLD, 9));
        levelLabel.setForeground(Color.WHITE);
        levelLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(levelLabel, BorderLayout.SOUTH);
        
        // Ajout des effets de survol
        setupMouseEffects();
        
        // Tooltip
        setToolTip();
    }
    
    
    /**
     * Crée le bouton de service avec une icône électricité
     */
    private void createServiceButton() {
        serviceButton = new JButton("⚡");
        serviceButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        serviceButton.setForeground(Color.YELLOW);
        serviceButton.setBackground(new Color(220, 20, 20)); // Rouge vif
        serviceButton.setPreferredSize(new Dimension(30, 20));
        serviceButton.setMinimumSize(new Dimension(30, 20));
        serviceButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.YELLOW, 1),
            BorderFactory.createEmptyBorder(2, 2, 2, 2)
        ));
        serviceButton.setFocusPainted(false);
        serviceButton.setOpaque(true);
        
        // Effet de survol pour le bouton
        serviceButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                serviceButton.setBackground(new Color(255, 50, 50));
                serviceButton.setForeground(Color.WHITE);
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                serviceButton.setBackground(new Color(220, 20, 20));
                serviceButton.setForeground(Color.YELLOW);
            }
        });
        
        // Tooltip pour le bouton
        serviceButton.setToolTipText("Cliquez pour fournir l'électricité à cette résidence");
    }
    
    
    /**
     * Met à jour l'apparence selon l'état énergétique
     */
    private void updateAppearance() {
        if (this.residence.isEnergySatisfied()) {
            setBackground(new Color(100, 255, 100)); // Vert pour satisfaite
            setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(80, 200, 80), 2),
                BorderFactory.createEmptyBorder(3, 3, 3, 3)
            ));
        } else {
            setBackground(new Color(255, 100, 100)); // Rouge pour non satisfaite
            setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 80, 80), 2),
                BorderFactory.createEmptyBorder(3, 3, 3, 3)
            ));
        }
    }
    
    /**
     * Configure les effets de la souris
     */
    private void setupMouseEffects() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                Color currentBg = getBackground();
                setBackground(currentBg.brighter());
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                repaint();
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                updateAppearance();
                setCursor(Cursor.getDefaultCursor());
                repaint();
            }
        });
    }
    
    /**
     * Configuration du tooltip
     */
    private void setToolTip() {
        String tooltip = String.format(
            "<html><b>Résidence Niveau %d</b><br/>" +
            "Demande: %.1f kW<br/>" +
            "Pouvoir d'achat: %.1f $<br/>" +
            "État: %s</html>",
            residence.getLevel().getLevel(),
            residence.getEnergyDemand(),
            residence.getBuyingPower(),
            residence.isEnergySatisfied() ? "Alimentée" : "Sans électricité"
        );
        setToolTipText(tooltip);
    }
    
    /**
     * Crée l'icône de la maison
     */
    private Icon createHouseIcon() {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int size = Math.min(getIconWidth(), getIconHeight()) - 4;
                int houseX = x + 2;
                int houseY = y + 6;
                
                // Corps de la maison
                g2d.setColor(Color.WHITE);
                g2d.fillRect(houseX, houseY, size, size - 4);
                
                // Toit
                g2d.setColor(new Color(139, 69, 19)); // Marron
                int[] xPoints = {houseX, houseX + size/2, houseX + size};
                int[] yPoints = {houseY, houseY - 8, houseY};
                g2d.fillPolygon(xPoints, yPoints, 3);
                
                // Porte
                g2d.setColor(new Color(101, 67, 33)); // Marron foncé
                g2d.fillRect(houseX + size/3, houseY + size/2, size/6, size/2 - 4);
                
                // Fenêtre (couleur selon état énergétique)
                g2d.setColor(residence.isEnergySatisfied() ? Color.YELLOW : Color.DARK_GRAY);
                g2d.fillRect(houseX + 2*size/3, houseY + size/3, size/5, size/5);
                
                // Bordure de la fenêtre
                g2d.setColor(Color.BLACK);
                g2d.drawRect(houseX + 2*size/3, houseY + size/3, size/5, size/5);
            }
            
            @Override
            public int getIconWidth() { 
                return getWidth() - 10; 
            }
            
            @Override
            public int getIconHeight() { 
                return getHeight() - 20; 
            }
        };
    }
    
    /**
     * Met à jour l'affichage de la résidence
     */
    public void updateInfo() {
        // Mettre à jour l'apparence et le tooltip
        updateAppearance();
        setToolTip();
        
        // Mettre à jour l'icône pour refléter l'état énergétique
        iconLabel.setIcon(createHouseIcon());
        
        // Obtenir le panel central
        JPanel centerPanel = (JPanel) getComponent(0);
        
        // Gestion du bouton de service selon l'état énergétique
        if (!residence.isEnergySatisfied()) {
            // Si pas satisfaite et pas de bouton, créer et ajouter le bouton
            if (serviceButton == null) {
                createServiceButton();
                centerPanel.add(serviceButton, BorderLayout.SOUTH);
            }
        } else {
            // Si satisfaite et bouton présent, retirer le bouton
            if (serviceButton != null) {
                centerPanel.remove(serviceButton);
                serviceButton = null;
            }
        }
        
        // Ajuster la taille selon le niveau
        int size = 45 + residence.getLevel().getLevel() * 8;
        setPreferredSize(new Dimension(size, size));
        setMinimumSize(new Dimension(size, size));
        
        // Revalidation et repaint
        this.revalidate();
        this.repaint();
    }
    
    /**
     * Retourne le modèle de la résidence
     * @return 
     */
    public Residence getResidence() {
        return residence;
    }
    
    /**
     * Retourne le bouton de service (pour connecter des actions personnalisées)
     * @return 
     */
    public JButton getServiceButton() {
        return serviceButton;
    }
}