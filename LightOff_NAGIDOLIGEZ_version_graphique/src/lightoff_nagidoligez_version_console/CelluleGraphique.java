package lightoff_nagidoligez_version_console;
import java.awt.Graphics;
import javax.swing.JButton;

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
        super.paintComponent(g);
        this.setText(celluleLumineuseAssociee.toString()); // "X" ou "O"
    }
}

