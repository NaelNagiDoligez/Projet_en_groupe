package lightoff_nagidoligez_version_console;
import java.util.Scanner;

/**
 * Représente une partie du jeu LightOff en mode console.
 * Gère l'interaction joueur + grille.
 */
public class Partie {

    /** Grille de jeu */
    public GrilleDeJeu grille;

    /** Compteur de coups */
    public int nbCoups;

    // Paramètres console (on fixe 10x10 comme décidé)
    private static final int NB_LIGNES = 10;
    private static final int NB_COLONNES = 10;

    // Nombre de tours de mélange (comme dans les consignes d'initialisation)
    private static final int NB_TOURS_MELANGE = 10;

    /**
     * Constructeur : crée la grille et initialise nbCoups à 0.
     */
    public Partie() {
        this.grille = new GrilleDeJeu(NB_LIGNES, NB_COLONNES);
        this.nbCoups = 0;
    }

    /**
     * Initialise la partie (mélange la grille et remet le compteur de coups à zéro).
     */
    public void initialiserPartie() {
        nbCoups = 0;
        grille.eteindreToutesLesCellules();
        grille.melangerMatriceAleatoirement(NB_TOURS_MELANGE);
    }

    /**
     * Lance une partie complète en console :
     * - affiche la grille
     * - demande des coups
     * - applique le coup
     * - incrémente nbCoups et ré-affiche la grille
     * jusqu'à ce que toutes les cellules soient éteintes.
     */
    public void lancerPartie() {
        Scanner sc = new Scanner(System.in);

        afficherAide();

        System.out.println("\nGrille initiale :");
        System.out.println(grille);

        while (!grille.cellulesToutesEteintes()) {

            System.out.println("Coup #" + (nbCoups + 1) + " (ex: L B | C 7 | D+ | D- | H pour aide | Q pour quitter)");
            System.out.print("> ");
            String saisie = sc.nextLine().trim();

            if (saisie.isEmpty()) {
                System.out.println("Saisie vide. Réessaie.");
                continue;
            }

            // Quitter
            if (saisie.equalsIgnoreCase("Q")) {
                System.out.println("Partie quittée. Coups joués : " + nbCoups);
                return;
            }

            // Aide
            if (saisie.equalsIgnoreCase("H") || saisie.equalsIgnoreCase("HELP")) {
                afficherAide();
                continue;
            }

            boolean coupValide = appliquerCoupConsole(saisie);

            if (coupValide) {
                nbCoups++;
                System.out.println("\nCoups joués : " + nbCoups);
                System.out.println(grille);
            } else {
                System.out.println("Coup invalide. Tape H pour voir les formats acceptés.");
            }
        }

        System.out.println("BRAVO ! Toutes les cellules sont éteintes.");
        System.out.println("Nombre total de coups : " + nbCoups);
    }

    // ----------------- Méthodes utilitaires -----------------

    private void afficherAide() {
        System.out.println("=== LightOff (console) ===");
        System.out.println("Objectif : éteindre toutes les cellules.");
        System.out.println("Formats de coups :");
        System.out.println("  L <lettre>  -> active une LIGNE (A..J pour une grille 10x10). Exemple : L B");
        System.out.println("  C <chiffre> -> active une COLONNE (0..9). Exemple : C 7");
        System.out.println("  D+          -> active la diagonale descendante (↘)");
        System.out.println("  D-          -> active la diagonale montante (↗)");
        System.out.println("Raccourcis acceptés : sans espace (LB, C7, D+), minuscules/majuscules.");
    }

    /**
     * Applique un coup saisi au clavier.
     * @param saisie texte entré par l'utilisateur
     * @return true si un coup valide a été appliqué, false sinon
     */
    private boolean appliquerCoupConsole(String saisie) {
        // On enlève les espaces pour accepter "L B" et "LB"
        String s = saisie.replace(" ", "").toUpperCase();

        // Ligne : L<LETTRE>
        if (s.length() == 2 && s.charAt(0) == 'L') {
            int idxLigne = lettreVersIndex(s.charAt(1));
            if (idxLigne >= 0 && idxLigne < grille.nbLignes) {
                grille.activerLigneDeCellules(idxLigne);
                return true;
            }
            return false;
        }

        // Colonne : C<nombre> (ici 0..9, mais on parse quand même un int)
        if (s.length() >= 2 && s.charAt(0) == 'C') {
            try {
                int idxCol = Integer.parseInt(s.substring(1));
                if (idxCol >= 0 && idxCol < grille.nbColonnes) {
                    grille.activerColonneDeCellules(idxCol);
                    return true;
                }
            } catch (NumberFormatException e) {
                return false;
            }
            return false;
        }

        // Diagonales : D+ ou D-
        if (s.equals("D+") ) {
            grille.activerDiagonaleDescendante();
            return true;
        }
        if (s.equals("D-")) {
            grille.activerDiagonaleMontante();
            return true;
        }

        return false;
    }

    /**
     * Convertit une lettre (A=0, B=1, ...) en index.
     */
    private int lettreVersIndex(char lettre) {
        if (lettre < 'A' || lettre > 'Z') return -1;
        return lettre - 'A';
    }
}
