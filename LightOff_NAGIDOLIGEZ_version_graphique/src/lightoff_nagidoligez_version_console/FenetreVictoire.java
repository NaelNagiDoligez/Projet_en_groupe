package lightoff_nagidoligez_version_console;

import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class FenetreVictoire extends JFrame {

    private final FenetrePrincipale parent;
    private final int nbCoups;

    public FenetreVictoire(FenetrePrincipale parent, int nbCoups) {
        this.parent = parent;
        this.nbCoups = nbCoups;

        initUI();
    }

    private void initUI() {
        setTitle("Victoire !");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(360, 220);
        setLocationRelativeTo(null);
        setLayout(null);
        setResizable(false);

        JLabel titre = new JLabel("GAGNÉ !", SwingConstants.CENTER);
        titre.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titre.setBounds(0, 20, 360, 40);
        add(titre);

        JLabel score = new JLabel("Nombre de coups : " + nbCoups, SwingConstants.CENTER);
        score.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        score.setBounds(0, 70, 360, 25);
        add(score);

        JButton btnRejouer = new JButton("Rejouer");
        btnRejouer.setBounds(50, 120, 120, 35);
        btnRejouer.addActionListener(e -> {
            parent.rejouer();
            dispose();
        });
        add(btnRejouer);

        JButton btnAccueil = new JButton("Accueil");
        btnAccueil.setBounds(190, 120, 120, 35);
        btnAccueil.addActionListener(e -> {
            parent.retourAccueil();
            dispose();
        });
        add(btnAccueil);
    }
}

