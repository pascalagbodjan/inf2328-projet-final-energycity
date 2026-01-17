/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.views;

import energycity.controllers.GameController;
import energycity.models.City;
import energycity.models.PowerPlant;
import energycity.models.Residence;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

/**
 * Vue graphique de la ville
 * Centre de la fenêtre principale
 */

/**
 *
 * @author pasca
 */
public class CityView extends JPanel {
    
    private final GameController controller;
    private JPanel headerPanel;
    private JLabel titleLabel;
    private JPanel powerPlantsPanel;
    private JPanel residencesPanel;
    private JScrollPane scrollPane;
    private final List<PowerPlantComponent> powerPlantComponents;
    private final List<ResidenceComponent> residenceComponents;
    private City lastKnownCity; // Garde une référence à la dernière ville connue pour détecter les resets
    
    /**
     * Constructeur de la vue de la ville
     * @param controller Contrôleur du jeu
     */
    public CityView(GameController controller) {
        this.controller = controller;
        this.powerPlantComponents = new ArrayList<>();
        this.residenceComponents = new ArrayList<>();
        this.lastKnownCity = null; // Sera initialisé lors du premier refresh
        
        // Configuration du panel principal
        setLayout(new BorderLayout());
        setBackground(new Color(30, 30, 35));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(70, 70, 75), 2),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        // Création des composants
        createHeaderPanel();
        createMainContent();
        
        // Assemblage
        add(headerPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        
        // Initialisation avec les données actuelles
        refreshComponents();
    }
    
    
    /**
     * Rafraîchit l'affichage de la ville
     */
    public void refresh() {
        refreshComponents();
        
        // S'assurer que tout est redéssiné correctement
        revalidate();
        repaint();
    }
    
    
    /**
     * Crée le panel d'en-tête avec le titre de la ville
     */
    private void createHeaderPanel() {
        headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(30, 30, 35));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        // Titre de la ville
        titleLabel = new JLabel(controller.getCity().getName());
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(new Color(200, 200, 200));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        // Ligne de séparation
        JPanel separatorPanel = new JPanel();
        separatorPanel.setBackground(new Color(70, 70, 75));
        separatorPanel.setPreferredSize(new Dimension(0, 2));
        headerPanel.add(separatorPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Crée le contenu principal avec les panneaux de bâtiments
     */
    private void createMainContent() {
        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(30, 30, 35));
        
        // Panel des centrales électriques
        JPanel powerPlantsSection = new JPanel(new BorderLayout());
        powerPlantsSection.setBackground(new Color(30, 30, 35));
        powerPlantsSection.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        
        JLabel powerPlantsTitle = new JLabel("Centrales Électriques");
        powerPlantsTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        powerPlantsTitle.setForeground(new Color(180, 180, 180));
        powerPlantsSection.add(powerPlantsTitle, BorderLayout.NORTH);
        
        powerPlantsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8)); // Espacement réduit
        powerPlantsPanel.setBackground(new Color(35, 35, 40));
        powerPlantsPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(70, 70, 75)),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        // Wrapper avec scroll pour les centrales
        JScrollPane powerPlantsScrollPane = new JScrollPane(powerPlantsPanel);
        powerPlantsScrollPane.setBackground(new Color(35, 35, 40));
        powerPlantsScrollPane.getViewport().setBackground(new Color(35, 35, 40));
        powerPlantsScrollPane.setBorder(null);
        powerPlantsScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        powerPlantsScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        powerPlantsScrollPane.setPreferredSize(new Dimension(0, 120)); // Hauteur fixe plus petite
        
        powerPlantsSection.add(powerPlantsScrollPane, BorderLayout.CENTER);
        
        // Panel des résidences avec un layout en grille
        JPanel residencesSection = new JPanel(new BorderLayout());
        residencesSection.setBackground(new Color(30, 30, 35));
        residencesSection.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        
        JLabel residencesTitle = new JLabel("Résidences");
        residencesTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        residencesTitle.setForeground(new Color(180, 180, 180));
        residencesSection.add(residencesTitle, BorderLayout.NORTH);
        
        residencesPanel = new JPanel();
        residencesPanel.setLayout(new WrapLayout(FlowLayout.LEFT, 8, 8));
        residencesPanel.setBackground(new Color(35, 35, 40));
        residencesPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(70, 70, 75)),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        // Wrapper avec scroll pour les résidences
        JScrollPane residencesScrollPane = new JScrollPane(residencesPanel);
        residencesScrollPane.setBackground(new Color(35, 35, 40));
        residencesScrollPane.getViewport().setBackground(new Color(35, 35, 40));
        residencesScrollPane.setBorder(null);
        residencesScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        residencesScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        residencesScrollPane.setPreferredSize(new Dimension(0, 200)); // Hauteur fixe avec scroll
        
        residencesSection.add(residencesScrollPane, BorderLayout.CENTER);
        
        // Assembage des sections
        mainPanel.add(powerPlantsSection, BorderLayout.NORTH);
        mainPanel.add(residencesSection, BorderLayout.CENTER);
        
        // Ajout de la légende
        LegendComponent legendComponent = new LegendComponent();
        mainPanel.add(legendComponent, BorderLayout.SOUTH);
        
        // Scroll pane pour permettre le défilement si nécessaire
        scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBackground(new Color(30, 30, 35));
        scrollPane.getViewport().setBackground(new Color(30, 30, 35));
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
    }
    
    /**
     * Rafraîchit tous les composants avec les données actuelles
     */
    private void refreshComponents() {
        // Mise à jour du titre
        titleLabel.setText(controller.getCity().getName());
        
        // Rafraîchir les centrales électriques
        refreshPowerPlants();
        
        // Rafraîchir les résidences
        refreshResidences();
        
        // Revalidation et repaint
        revalidate();
        repaint();
    }
    
    /**
     * Rafraîchit les composants des centrales électriques
     */
    private void refreshPowerPlants() {
        City currentCity = controller.getCity();
        List<PowerPlant> currentPlants = currentCity.getPowerPlants();
        
        // Vérifier si la ville a changé (reset du jeu) ou si le nombre de centrales est différent
        boolean cityChanged = (lastKnownCity != currentCity);
        boolean countChanged = (powerPlantComponents.size() != currentPlants.size());
        
        if (cityChanged || countChanged) {
            // Supprimer les composants obsolètes
            powerPlantComponents.clear();
            powerPlantsPanel.removeAll();
            
            // Ajouter les nouveaux composants
            for (PowerPlant plant : currentPlants) {
                PowerPlantComponent component = new PowerPlantComponent(plant, controller);
                powerPlantComponents.add(component);
                powerPlantsPanel.add(component);
            }
            
            powerPlantsPanel.revalidate();
            powerPlantsPanel.repaint();
        } else {
            // Mettre à jour les composants existants
            for (int i = 0; i < powerPlantComponents.size() && i < currentPlants.size(); i++) {
                PowerPlantComponent component = powerPlantComponents.get(i);
                // Mettre à jour les informations
                component.updateInfo();
            }
        }
    }
    
    /**
     * Rafraîchit les composants des résidences
     */
    private void refreshResidences() {
        City currentCity = controller.getCity();
        List<Residence> currentResidences = currentCity.getResidences();
        
        // Vérifier si la ville a changé (reset du jeu) ou si le nombre de résidences est différent
        boolean cityChanged = (lastKnownCity != currentCity);
        boolean countChanged = (residenceComponents.size() != currentResidences.size());
        
        if (cityChanged || countChanged) {
            // Supprimer les composants obsolètes
            residenceComponents.clear();
            residencesPanel.removeAll();
            
            // Mettre à jour la référence à la ville
            lastKnownCity = currentCity;
            
            // Ajouter les nouveaux composants
            for (Residence residence : currentResidences) {
                ResidenceComponent component = new ResidenceComponent(residence);
                
                // Connecter le bouton à le controleur
                if (component.getServiceButton() != null) {
                    component.getServiceButton().addActionListener(e -> {
                        boolean success = controller.sellElectricityToResidence(residence, this);
                        if (success) {
                            // Mettre à jour l'affichage
                            component.updateInfo();
                            // Rafraîchir l'affichage
                            residencesPanel.revalidate();
                            residencesPanel.repaint();
                        }
                    });
                }
                
                residenceComponents.add(component);
                residencesPanel.add(component);
            }
        } else {
            // Mettre à jour les composants existants
            for (int i = 0; i < residenceComponents.size(); i++) {
                ResidenceComponent component = residenceComponents.get(i);
                Residence currentResidence = currentResidences.get(i);
                
                // Mettre à jour les informations du composant
                component.updateInfo();
                
                // Reconnecter le bouton au controleur
                if (component.getServiceButton() != null) {
                    // Supprimer les anciens listeners
                    for (var listener : component.getServiceButton().getActionListeners()) {
                        component.getServiceButton().removeActionListener(listener);
                    }
                    
                    // Ajouter le nouveau listener
                    component.getServiceButton().addActionListener(e -> {
                        boolean success = controller.sellElectricityToResidence(currentResidence, this);
                        if (success) {
                            component.updateInfo();
                            residencesPanel.revalidate();
                            residencesPanel.repaint();
                        }
                    });
                }
            }
        }
        
        // Rafraîchir l'affichage
        residencesPanel.revalidate();
        residencesPanel.repaint();
    }
    
    /**
     * Classe interne pour le composant de légende
     */
    private class LegendComponent extends JPanel {
        
        public LegendComponent() {
            setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
            setBackground(new Color(40, 40, 45));
            setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 70, 75)),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));
            setPreferredSize(new Dimension(0, 80));
            
            // Titre de la légende
            JLabel legendTitle = new JLabel("Légende: ");
            legendTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
            legendTitle.setForeground(new Color(180, 180, 180));
            add(legendTitle);
            
            // Éléments de légende pour les centrales
            add(createLegendItem(new Color(100, 100, 100), "Charbon"));
            add(createLegendItem(new Color(255, 200, 50), "Solaire"));
            add(createLegendItem(new Color(100, 200, 255), "Éolienne"));
            
            // Séparateur
            JLabel separator = new JLabel("|");
            separator.setForeground(Color.GRAY);
            add(separator);
            
            // Éléments de légende pour les résidences
            add(createLegendItem(new Color(100, 255, 100), "Alimentée"));
            add(createLegendItem(new Color(255, 100, 100), "Sans Électricité"));
        }
        
        private JPanel createLegendItem(Color color, String text) {
            JPanel item = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
            item.setOpaque(false);
            
            // Carré de couleur
            JPanel colorSquare = new JPanel();
            colorSquare.setBackground(color);
            colorSquare.setPreferredSize(new Dimension(15, 15));
            colorSquare.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            item.add(colorSquare);
            
            // Texte
            JLabel label = new JLabel(text);
            label.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            label.setForeground(Color.WHITE);
            item.add(label);
            
            return item;
        }
    }
}

