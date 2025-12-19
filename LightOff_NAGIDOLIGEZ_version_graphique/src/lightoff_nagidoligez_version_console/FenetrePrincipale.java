package lightoff_nagidoligez_version_console;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;

public class FenetrePrincipale extends javax.swing.JFrame {

    private GrilleDeJeu grille;
    private int nbCoups;

    private int nbLignes = 10;
    private int nbColonnes = 10;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FenetrePrincipale.class.getName());

    public FenetrePrincipale() {
        initComponents();
        
    setTitle("Lights Off - Accueil");
    setLocationRelativeTo(null); // centre
    setResizable(false);
    
        setPreferredSize(new java.awt.Dimension(600, 600));
           pack();                 // calcule la taille idéale
    setSize(650, 600);      // force ensuite
    setLocationRelativeTo(null);

// 1) Init logique
        this.grille = new GrilleDeJeu(nbLignes, nbColonnes);
        this.nbCoups = 0;
        initialiserPartie();

// 2) Grille graphique
        PanneauGrille.removeAll();
        PanneauGrille.setLayout(new GridLayout(nbLignes, nbColonnes));

        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                CelluleGraphique cg = new CelluleGraphique(grille.matriceCellules[i][j], 36, 36);
                PanneauGrille.add(cg);
            }
        }
PanneauBoutonsVerticaux.removeAll();
PanneauBoutonsVerticaux.setLayout(new GridLayout(nbLignes, 1, 8, 8));
// puis la boucle for qui ajoute les boutons


// 3) Boutons "lignes" dynamiques (méthode 8 - propre)
 PanneauBoutonsVerticaux.removeAll();
PanneauBoutonsVerticaux.setLayout(new GridLayout(nbLignes, 1, 10, 10)); // gaps un peu plus grands

for (int i = 0; i < nbLignes; i++) {
    String lettre = String.valueOf((char)('A' + i));
    BoutonAction bouton_ligne = new BoutonAction(lettre);

    bouton_ligne.setToolTipText("Activer ligne "+ lettre);
    bouton_ligne.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

    final int idx = i;
    bouton_ligne.addActionListener(e -> jouerLigne(idx));

    PanneauBoutonsVerticaux.add(bouton_ligne);
}

// 4) Boutons "colonnes" dynamiques (horizontaux)
PanneauBoutonsHorizontaux.removeAll();
PanneauBoutonsHorizontaux.setLayout(new GridLayout(1, nbColonnes, 10, 10)); // gaps

for (int j = 0; j < nbColonnes; j++) {
    BoutonAction bouton_colonne = new BoutonAction(String.valueOf(j)); // 0..9
    bouton_colonne.setToolTipText("Activer colonne " + j);
    bouton_colonne.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

    final int idx = j;
    bouton_colonne.addActionListener(e -> jouerColonne(idx));

    PanneauBoutonsHorizontaux.add(bouton_colonne);
}

// 5) Boutons diagonales (panneau en bas, 2 cases)
        PanneauDiagonales.removeAll();
        PanneauDiagonales.setLayout(new GridLayout(1, 2, 12, 12));

        JButton btnDiagDesc = new JButton("↘");
        btnDiagDesc.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jouerDiagonaleDesc();
            }
        });

        JButton btnDiagMont = new JButton("↗");
        btnDiagMont.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jouerDiagonaleMont();
            }
        });

        PanneauDiagonales.add(btnDiagDesc);
        PanneauDiagonales.add(btnDiagMont);

// refresh Swing
        this.pack();
        this.revalidate();
        this.repaint();

    }

    private void jouerDiagonaleDesc() {
    grille.activerDiagonaleDescendante();
    nbCoups++;
    repaint();
    verifierFin();
}

private void jouerDiagonaleMont() {
    grille.activerDiagonaleMontante();
    nbCoups++;
    repaint();
    verifierFin();
}

    private void jouerColonne(int idxColonne) {
        grille.activerColonneDeCellules(idxColonne);
        nbCoups++;
        repaint();
        verifierFin();
    }

    public void initialiserPartie() {
        nbCoups = 0;
        grille.eteindreToutesLesCellules();
        grille.melangerMatriceAleatoirement(10);
        repaint();
    }

    private void jouerLigne(int idxLigne) {
        grille.activerLigneDeCellules(idxLigne);
        nbCoups++;
        repaint();
        verifierFin();
    }

    private void verifierFin() {
        if (grille.cellulesToutesEteintes()) {
            System.out.println("Victoire en " + nbCoups + " coups !");
            desactiverBoutonsAction();
            
        FenetreVictoire f = new FenetreVictoire(this, nbCoups);
        f.setVisible(true);
        }
    }

private void desactiverBoutonsAction() {
    for (java.awt.Component c : PanneauBoutonsVerticaux.getComponents()) c.setEnabled(false);
    for (java.awt.Component c : PanneauBoutonsHorizontaux.getComponents()) c.setEnabled(false);
    for (java.awt.Component c : PanneauDiagonales.getComponents()) c.setEnabled(false);
}

public void retourAccueil() {
    Accueil accueil = new Accueil();
    accueil.setVisible(true);
    this.dispose(); // ferme le jeu => reset garanti quand tu relances via "Jouer"
}

public void rejouer() {
    // réactive les boutons
    for (java.awt.Component c : PanneauBoutonsVerticaux.getComponents()) c.setEnabled(true);
    for (java.awt.Component c : PanneauBoutonsHorizontaux.getComponents()) c.setEnabled(true);
    for (java.awt.Component c : PanneauDiagonales.getComponents()) c.setEnabled(true);

    // relance une partie
    initialiserPartie();
    repaint();
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PanneauGrille = new javax.swing.JPanel();
        PanneauBoutonsHorizontaux = new javax.swing.JPanel();
        PanneauBoutonsVerticaux = new javax.swing.JPanel();
        PanneauDiagonales = new javax.swing.JPanel();
        btnAccueil = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        PanneauGrille.setBackground(new java.awt.Color(204, 204, 255));

        javax.swing.GroupLayout PanneauGrilleLayout = new javax.swing.GroupLayout(PanneauGrille);
        PanneauGrille.setLayout(PanneauGrilleLayout);
        PanneauGrilleLayout.setHorizontalGroup(
            PanneauGrilleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        PanneauGrilleLayout.setVerticalGroup(
            PanneauGrilleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );

        getContentPane().add(PanneauGrille, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 70, 400, 400));

        PanneauBoutonsHorizontaux.setBackground(new java.awt.Color(204, 255, 204));

        javax.swing.GroupLayout PanneauBoutonsHorizontauxLayout = new javax.swing.GroupLayout(PanneauBoutonsHorizontaux);
        PanneauBoutonsHorizontaux.setLayout(PanneauBoutonsHorizontauxLayout);
        PanneauBoutonsHorizontauxLayout.setHorizontalGroup(
            PanneauBoutonsHorizontauxLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        PanneauBoutonsHorizontauxLayout.setVerticalGroup(
            PanneauBoutonsHorizontauxLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        getContentPane().add(PanneauBoutonsHorizontaux, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 10, 400, 40));

        PanneauBoutonsVerticaux.setBackground(new java.awt.Color(204, 255, 204));

        javax.swing.GroupLayout PanneauBoutonsVerticauxLayout = new javax.swing.GroupLayout(PanneauBoutonsVerticaux);
        PanneauBoutonsVerticaux.setLayout(PanneauBoutonsVerticauxLayout);
        PanneauBoutonsVerticauxLayout.setHorizontalGroup(
            PanneauBoutonsVerticauxLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );
        PanneauBoutonsVerticauxLayout.setVerticalGroup(
            PanneauBoutonsVerticauxLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );

        getContentPane().add(PanneauBoutonsVerticaux, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 50, 400));

        PanneauDiagonales.setBackground(new java.awt.Color(204, 255, 204));

        javax.swing.GroupLayout PanneauDiagonalesLayout = new javax.swing.GroupLayout(PanneauDiagonales);
        PanneauDiagonales.setLayout(PanneauDiagonalesLayout);
        PanneauDiagonalesLayout.setHorizontalGroup(
            PanneauDiagonalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        PanneauDiagonalesLayout.setVerticalGroup(
            PanneauDiagonalesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        getContentPane().add(PanneauDiagonales, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 490, 400, 50));

        btnAccueil.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnAccueil.setText("ACCUEIL");
        btnAccueil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAccueilActionPerformed(evt);
            }
        });
        getContentPane().add(btnAccueil, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 250, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAccueilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAccueilActionPerformed
    retourAccueil();
    }//GEN-LAST:event_btnAccueilActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FenetrePrincipale().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanneauBoutonsHorizontaux;
    private javax.swing.JPanel PanneauBoutonsVerticaux;
    private javax.swing.JPanel PanneauDiagonales;
    private javax.swing.JPanel PanneauGrille;
    private javax.swing.JButton btnAccueil;
    // End of variables declaration//GEN-END:variables
}
