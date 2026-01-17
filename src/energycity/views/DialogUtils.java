package energycity.views;

import javax.swing.*;
import java.awt.*;

/**
 * Classe utilitaire pour créer des dialogues dans le jeux
 */

/**
 *
 * @author victoire
 */
public class DialogUtils {
    
    /**
     * Affiche un dialogue d'erreur
     */
    public static void showErrorDialog(JFrame parent, String title, String message, String details) {
        showCustomDialog(parent, title, message, details, Color.RED, "❌");
    }
    

    
    /**
     * Crée un dialogue personnalisé avec le style du jeu
     */
    private static void showCustomDialog(JFrame parent, String title, String message, 
                                       String details, Color accentColor, String icon) {
        JDialog dialog = new JDialog(parent, title, true);
        dialog.setSize(400, 400);
        dialog.setLocationRelativeTo(parent);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setLayout(new BorderLayout());
        
        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // En-tête avec icône
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        JLabel titleLabel = new JLabel(icon + " " + title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(accentColor);
        
        JLabel messageLabel = new JLabel("<html>" + message + "</html>");
        messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        headerPanel.add(titleLabel, BorderLayout.NORTH);
        headerPanel.add(messageLabel, BorderLayout.SOUTH);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Détails (si disponibles)
        if (details != null && !details.trim().isEmpty()) {
            JTextArea detailsArea = new JTextArea(details);
            detailsArea.setEditable(false);
            detailsArea.setOpaque(false);
            detailsArea.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            detailsArea.setLineWrap(true);
            detailsArea.setWrapStyleWord(true);
            
            JScrollPane scrollPane = new JScrollPane(detailsArea);
            scrollPane.setBorder(BorderFactory.createEmptyBorder());
            scrollPane.setPreferredSize(new Dimension(350, 80));
            
            mainPanel.add(scrollPane, BorderLayout.CENTER);
        }
        
        // Bouton OK
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        
        JButton okButton = new JButton("D'accord");
        okButton.setBackground(accentColor);
        okButton.setForeground(Color.WHITE);
        okButton.setFocusPainted(false);
        okButton.addActionListener(e -> dialog.dispose());
        
        buttonPanel.add(okButton);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.add(mainPanel);
        dialog.setVisible(true);
    }
}