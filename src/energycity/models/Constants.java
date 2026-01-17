/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.models;

/**
 * Classe utilitaire contenant toutes les constantes du jeu
 */

/**
 *
 * @author pasca
 */
public class Constants {
    // Constantes économiques
    public static final double INITIAL_MONEY = 7000.0; // Argent de départ
    public static final double MIN_HAPPINESS_THRESHOLD = 20.0; // Seuil de bonheur minimum avant la fin du jeu (en %)
    
    // Constantes de coûts d'exploitation (nouveaux coûts de production par cycle)
    public static final double COAL_OPERATION_COST = 120.0; // Coût d'exploitation charbon $/cycle
    public static final double SOLAR_OPERATION_COST = 15.0;  // Coût d'exploitation solaire $/cycle
    public static final double WIND_OPERATION_COST = 35.0;   // Coût d'exploitation éolien $/cycle
    
    // Constantes de coûts
    public static final double UPGRADE_COST_MULTIPLIER = 1.3; // Multiplicateur de coût pour chaque niveau d'amélioration
    
    // Constantes de production
    public static final double PRODUCTION_MULTIPLIER = 1.5; // Multiplicateur de production pour chaque niveau d'amélioration
    
    // Constantes de bonheur individuel des résidences
    public static final double RESIDENCE_INITIAL_HAPPINESS = 1.0; // Bonheur initial de chaque résidence (100%)
    public static final double HAPPINESS_DECREASE_NO_ELECTRICITY = 0.4; // Diminution du bonheur par cycle sans électricité
    public static final double HAPPINESS_SATISFIED_VALUE = 1.0; // Bonheur quand une résidence est satisfaite (100%)
    
    // Constantes de résidences
    public static final int INITIAL_RESIDENCES = 3; // Moins de résidences au début

    // Constance de cycle
    public static final int CYCLES_DURATION = 10000; // 10 secondes par cycle (un cycle correspond à une semaine)
    
    // Constructeur privé pour empêcher l'instanciation
    private Constants() {
        throw new UnsupportedOperationException("Cette classe ne peut pas être instancié");
    }
}
