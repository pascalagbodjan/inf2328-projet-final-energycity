/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simcitybuilditv1;

import energycity.controllers.GameController;
import energycity.views.MainView;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.awt.Color;


/**
 *
 * @author victoire
 */
public class SimcityBuilditV1 {

    /**
     * @param args the command line arguments
     */
     public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            
            UIManager.put("control", new Color(45, 45, 48));
            UIManager.put("info", new Color(45, 45, 48));
            UIManager.put("nimbusBase", new Color(18, 30, 49));
            UIManager.put("nimbusAlertYellow", new Color(248, 187, 0));
            UIManager.put("nimbusDisabledText", new Color(128, 128, 128));
            UIManager.put("nimbusFocus", new Color(115, 164, 209));
            UIManager.put("nimbusGreen", new Color(176, 179, 50));
            UIManager.put("nimbusInfoBlue", new Color(66, 139, 221));
            UIManager.put("nimbusLightBackground", new Color(45, 45, 48));
            UIManager.put("nimbusOrange", new Color(191, 98, 4));
            UIManager.put("nimbusRed", new Color(169, 46, 34));
            UIManager.put("nimbusSelectedText", new Color(255, 255, 255));
            UIManager.put("nimbusSelectionBackground", new Color(104, 93, 156));
            UIManager.put("text", new Color(230, 230, 230));
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Lancer l'interface graphique
        SwingUtilities.invokeLater(() -> {
            // Crée le contrôleur de jeu
            GameController controller = new GameController("Energy Game", "Lomé");
            
            // Crée et affiche la fenêtre principale
            MainView mainView = new MainView(controller);
            mainView.setVisible(true);
            
            // Démarre le jeu
            controller.startGame();
        });
    }
    
}
