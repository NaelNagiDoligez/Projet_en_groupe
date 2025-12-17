package lightoff_nagidoligez_version_console;

import java.util.Random;

public class GrilleDeJeu {

    public CelluleLumineuse[][] matriceCellules;
    public int nbLignes;
    public int nbColonnes;

    private final Random random = new Random();

    public GrilleDeJeu(int p_nbLignes, int p_nbColonnes) {
        this.nbLignes = p_nbLignes;
        this.nbColonnes = p_nbColonnes;

        this.matriceCellules = new CelluleLumineuse[nbLignes][nbColonnes];

        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                this.matriceCellules[i][j] = new CelluleLumineuse();
            }
        }
    }

    public void eteindreToutesLesCellules() {
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                matriceCellules[i][j].eteindreCellule();
            }
        }
    }

    public void activerLigneDeCellules(int idLigne) {
        if (idLigne < 0 || idLigne >= nbLignes) return;

        for (int j = 0; j < nbColonnes; j++) {
            matriceCellules[idLigne][j].activerCellule();
        }
    }

    public void activerColonneDeCellules(int idColonne) {
        if (idColonne < 0 || idColonne >= nbColonnes) return;

        for (int i = 0; i < nbLignes; i++) {
            matriceCellules[i][idColonne].activerCellule();
        }
    }

    public void activerDiagonaleDescendante() {
        int n = Math.min(nbLignes, nbColonnes);
        for (int i = 0; i < n; i++) {
            matriceCellules[i][i].activerCellule();
        }
    }

    public void activerDiagonaleMontante() {
        int n = Math.min(nbLignes, nbColonnes);
        for (int i = 0; i < n; i++) {
            int j = (nbColonnes - 1) - i;
            matriceCellules[i][j].activerCellule();
        }
    }

    /**
     * Active aléatoirement une ligne, une colonne, OU une des deux diagonales.
     * (On suit l’idée “utilise les 4 méthodes précédentes”.)
     */
    public void activerLigneColonneOuDiagonaleAleatoire() {
        int choix = random.nextInt(4); // 0..3
        switch (choix) {
            case 0 -> activerLigneDeCellules(random.nextInt(nbLignes));
            case 1 -> activerColonneDeCellules(random.nextInt(nbColonnes));
            case 2 -> activerDiagonaleDescendante();
            case 3 -> activerDiagonaleMontante();
        }
    }

    public void melangerMatriceAleatoirement(int nbTours) {
        eteindreToutesLesCellules();
        for (int k = 0; k < nbTours; k++) {
            activerLigneColonneOuDiagonaleAleatoire();
        }
    }

    public boolean cellulesToutesEteintes() {
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                if (!matriceCellules[i][j].estEteint()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        // En-tête colonnes
        sb.append("  |");
        for (int j = 0; j < nbColonnes; j++) {
            sb.append(" ").append(j).append(" |");
        }
        sb.append("\n");

        // Ligne de séparation
        sb.append("-".repeat(4 + nbColonnes * 4)).append("\n");

        // Lignes
        for (int i = 0; i < nbLignes; i++) {
            sb.append(i).append(" |");
            for (int j = 0; j < nbColonnes; j++) {
                sb.append(" ").append(matriceCellules[i][j].toString()).append(" |");
            }
            sb.append("\n");
            sb.append("-".repeat(4 + nbColonnes * 4)).append("\n");
        }

        return sb.toString();
    }
}
