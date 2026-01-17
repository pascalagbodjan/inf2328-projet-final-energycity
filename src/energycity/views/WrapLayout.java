/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package energycity.views;

import java.awt.*;

/**
 * Layout qui simule un FlowLayout mais qui englobe  automatiquement
 * les composants sur plusieurs lignes quand il n'y a plus de place.
 */

/**
 *
 * @author victoire
 */
public class WrapLayout extends FlowLayout {
    
    public WrapLayout() {
        super();
    }
    
    public WrapLayout(int align) {
        super(align);
    }
    
    public WrapLayout(int align, int hgap, int vgap) {
        super(align, hgap, vgap);
    }
    
    /**
     * Calcule la taille préférée du container
     */
    @Override
    public Dimension preferredLayoutSize(Container target) {
        return layoutSize(target, true);
    }
    
    /**
     * Calcule la taille minimale du container  
     */
    @Override
    public Dimension minimumLayoutSize(Container target) {
        Dimension minimum = layoutSize(target, false);
        minimum.width -= (getHgap() + 1);
        return minimum;
    }
    
    /**
     * Calcule la taille du layout
     */
    private Dimension layoutSize(Container target, boolean preferred) {
        synchronized (target.getTreeLock()) {
            // Chaque ligne doit faire la largeur du container
            int targetWidth = target.getSize().width;
            Container container = target;
            
            while (container.getSize().width == 0 && container.getParent() != null) {
                container = container.getParent();
            }
            targetWidth = container.getSize().width;
            
            if (targetWidth == 0) {
                targetWidth = Integer.MAX_VALUE;
            }
            
            int hgap = getHgap();
            int vgap = getVgap();
            Insets insets = target.getInsets();
            int horizontalInsetsAndGap = insets.left + insets.right + (hgap * 2);
            int maxWidth = targetWidth - horizontalInsetsAndGap;
            
            // Dimensionner chaque composant
            Dimension dim = new Dimension(0, 0);
            int rowWidth = 0;
            int rowHeight = 0;
            
            int nmembers = target.getComponentCount();
            
            for (int i = 0; i < nmembers; i++) {
                Component m = target.getComponent(i);
                
                if (m.isVisible()) {
                    Dimension d = preferred ? m.getPreferredSize() : m.getMinimumSize();
                    
                    // Vérifier si le composant peut tenir dans la ligne actuelle
                    if (rowWidth + d.width > maxWidth) {
                        // Sinon, on passe à la ligne suivante
                        addRow(dim, rowWidth, rowHeight);
                        rowWidth = d.width;
                        rowHeight = d.height;
                    } else {
                        // Si oui, on l'ajoute à la ligne actuelle
                        rowWidth += d.width + hgap;
                        rowHeight = Math.max(rowHeight, d.height);
                    }
                }
            }
            
            addRow(dim, rowWidth, rowHeight);
            
            dim.width += horizontalInsetsAndGap;
            dim.height += insets.top + insets.bottom + vgap * 2;
            
            // Réglage pour minimiser la largeur
            Container scrollPane = target.getParent();
            if (scrollPane instanceof javax.swing.JViewport) {
                dim.width = (int) scrollPane.getSize().getWidth();
            }
            
            return dim;
        }
    }
    
    /**
     * Ajoute une ligne aux dimensions
     */
    private void addRow(Dimension dim, int rowWidth, int rowHeight) {
        dim.width = Math.max(dim.width, rowWidth);
        
        if (dim.height > 0) {
            dim.height += getVgap();
        }
        
        dim.height += rowHeight;
    }
}