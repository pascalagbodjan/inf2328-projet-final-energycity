/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.views;

import java.awt.*;

/**
 * Composant visuel pour le rendu de la légende
 */

/**
 *
 * @author victoire
 */
public class LegendComponent {
    
    /**
     * Dessine la légende complète
     * @param g2d Contexte graphique 2D
     * @param width Largeur du panneau
     * @param height Hauteur du panneau
     */
    public static void drawLegend(Graphics2D g2d, int width, int height) {
        int legendY = height - 80;
        
        // Fond de la légende
        g2d.setColor(new Color(70, 70, 75));
        g2d.fillRect(10, legendY, width - 20, 70);
        
        g2d.setColor(new Color(180, 180, 180));
        g2d.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        g2d.drawString("Légende:", 20, legendY + 20);

        drawPowerPlantsLegend(g2d, legendY);
        drawResidencesLegend(g2d, legendY);
    }
    
    /**
     * Dessine la légende des centrales électriques
     * @param g2d Contexte graphique 2D
     * @param legendY Position Y de la légende
     */
    private static void drawPowerPlantsLegend(Graphics2D g2d, int legendY) {
        // Charbon
        g2d.setColor(new Color(100, 100, 100));
        g2d.fillRect(20, legendY + 30, 20, 20);
        g2d.setColor(Color.WHITE);
        g2d.drawString("Charbon", 45, legendY + 45);

        // Solaire
        g2d.setColor(new Color(255, 200, 50));
        g2d.fillRect(100, legendY + 30, 20, 20);
        g2d.setColor(Color.WHITE);
        g2d.drawString("Solaire", 125, legendY + 45);

        // Éolienne
        g2d.setColor(new Color(100, 200, 255));
        g2d.fillRect(180, legendY + 30, 20, 20);
        g2d.setColor(Color.WHITE);
        g2d.drawString("Éolienne", 205, legendY + 45);
    }
    
    /**
     * Dessine la légende des résidences
     * @param g2d Contexte graphique 2D
     * @param legendY Position Y de la légende
     */
    private static void drawResidencesLegend(Graphics2D g2d, int legendY) {
        // Satisfaite
        g2d.setColor(new Color(100, 255, 100));
        g2d.fillRect(280, legendY + 30, 20, 20);
        g2d.setColor(Color.WHITE);
        g2d.drawString("Satisfaite", 305, legendY + 45);

        // Sans énergie
        g2d.setColor(new Color(255, 100, 100));
        g2d.fillRect(400, legendY + 30, 20, 20);
        g2d.setColor(Color.WHITE);
        g2d.drawString("Sans Énergie", 425, legendY + 45);
    }
}