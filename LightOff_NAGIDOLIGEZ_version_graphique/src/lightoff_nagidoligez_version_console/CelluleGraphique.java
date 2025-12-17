package lightoff_nagidoligez_version_console;
import java.awt.Graphics;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Graphics;

public class CelluleGraphique extends JButton {

    private int largeur;
    private int hauteur;
    private CelluleLumineuse celluleLumineuseAssociee;

    public CelluleGraphique(CelluleLumineuse celluleLumineuseAssociee, int l, int h) {
        this.largeur = l;
        this.hauteur = h;
        this.celluleLumineuseAssociee = celluleLumineuseAssociee;
        
    }

@Override
protected void paintComponent(Graphics g) {
    int w = this.getWidth();
    int h = this.getHeight();

    // Couleur selon état (comme l'exemple du fichier)
    if (celluleLumineuseAssociee.estEteint()) {
        g.setColor(Color.red);
    } else {
        g.setColor(Color.yellow);
    }

    g.fillOval(2, 2, w - 4, h - 4);
}
}

