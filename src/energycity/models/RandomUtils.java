/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.models;

import java.util.Random;

/**
 * Classe utilitaire pour générer des valeurs aléatoires
 */

/**
 *
 * @author pasca
 */
public class RandomUtils {
    
    private static final Random random = new Random();
    
    /**
     * Génère un nombre aléatoire entre min et max (inclus)
     * @param min Valeur minimale
     * @param max Valeur maximale
     * @return Valeur aléatoire entre min et max
     */
    public static double randomBetween(double min, double max) {
        if (min > max) {
            throw new IllegalArgumentException("min doit être inférieur ou égal à max");
        }
        return min + (max - min) * random.nextDouble(); // Valeur entre min et max
    }
    
    /**
     * Génère un entier aléatoire entre min et max (inclus)
     * @param min Valeur minimale
     * @param max Valeur maximale
     * @return Entier aléatoire entre min et max
     */
    public static int randomBetween(int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("min doit être inférieur ou égal à max");
        }
        return min + random.nextInt(max - min + 1); // +1 pour inclure max
    }
    
    /**
     * Retourne true avec une probabilité donnée
     * @param probability Probabilité (entre 0.0 et 1.0)
     * @return true si l'événement se produit
     */
    public static boolean chance(double probability) {
        if (probability < 0.0 || probability > 1.0) {
            throw new IllegalArgumentException("La probabilité doit être entre 0 et 1");
        }
        // Retourne true avec une probabilité donnée qui est un double entre 0 et 1
        return random.nextDouble() < probability; 
    }
    
    // Constructeur privé pour empêcher l'instanciation
    private RandomUtils() {
        throw new UnsupportedOperationException("Cette classe ne peut pas être instanciée");
    }
}
