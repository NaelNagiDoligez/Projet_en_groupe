
import lightoff_nagidoligez_version_console.CelluleLumineuse;
import lightoff_nagidoligez_version_console.GrilleDeJeu;

public class TestsLightsOff {

public static void main(String[] args) {
    System.out.println("=== TESTS LightOff (console) ===");

    testCelluleLumineuse();

    testGrille_Constructeur_EtatInitial();
    testGrille_ActivationLigne();
    testGrille_ActivationColonne();
    testGrille_ActivationDiagonales();
    testGrille_Melange_ZeroTour_EteintTout();
    testGrille_Melange_NTours_NePlantePas();

    System.out.println("\n=== TOUS LES TESTS OK ===");
}


    // -------- OUTILS TEST --------
    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("ECHEC: " + message);
        }
    }

    private static void assertEquals(Object attendu, Object obtenu, String message) {
        if (attendu == null && obtenu == null) return;
        if (attendu != null && attendu.equals(obtenu)) return;
        throw new AssertionError("ECHEC: " + message + " | attendu=" + attendu + " obtenu=" + obtenu);
    }

    // -------- TESTS ETAPE 1 --------
    private static void testCelluleLumineuse() {
        System.out.println("\n-- testCelluleLumineuse --");

        CelluleLumineuse c = new CelluleLumineuse();
        assertTrue(c.estEteint(), "Une cellule nouvelle doit être éteinte");
        assertEquals("O", c.toString(), "toString doit afficher O si éteinte");

        c.activerCellule();
        assertTrue(!c.estEteint(), "Après activerCellule, la cellule doit être allumée");
        assertEquals("X", c.toString(), "toString doit afficher X si allumée");

        c.eteindreCellule();
        assertTrue(c.estEteint(), "Après eteindreCellule, la cellule doit être éteinte");
        assertEquals("O", c.toString(), "toString doit afficher O si éteinte");

        System.out.println("OK");
    }
// -------- OUTILS EN PLUS --------
private static int compterAllumees(GrilleDeJeu g) {
    int cpt = 0;
    for (int i = 0; i < g.nbLignes; i++) {
        for (int j = 0; j < g.nbColonnes; j++) {
            if (!g.matriceCellules[i][j].estEteint()) {
                cpt++;
            }
        }
    }
    return cpt;
}

private static void assertCelluleEteinte(GrilleDeJeu g, int i, int j, String msg) {
    assertTrue(g.matriceCellules[i][j].estEteint(), msg + " (" + i + "," + j + ")");
}

private static void assertCelluleAllumee(GrilleDeJeu g, int i, int j, String msg) {
    assertTrue(!g.matriceCellules[i][j].estEteint(), msg + " (" + i + "," + j + ")");
}

// -------- TESTS ETAPE 2 --------
private static void testGrille_Constructeur_EtatInitial() {
    System.out.println("\n-- testGrille_Constructeur_EtatInitial --");

    GrilleDeJeu g = new GrilleDeJeu(10, 10);

    assertEquals(10, g.nbLignes, "nbLignes doit valoir 10");
    assertEquals(10, g.nbColonnes, "nbColonnes doit valoir 10");
    assertTrue(g.matriceCellules != null, "matriceCellules ne doit pas être null");
    assertEquals(100, g.matriceCellules.length * g.matriceCellules[0].length, "taille matrice 10x10");

    // Toutes éteintes au départ
    assertTrue(g.cellulesToutesEteintes(), "toutes les cellules doivent être éteintes au départ");
    assertEquals(0, compterAllumees(g), "0 cellule allumée au départ");

    // toString contient au moins quelques éléments attendus
    String s = g.toString();
    assertTrue(s.contains("0"), "toString doit contenir des indices de colonnes");
    assertTrue(s.contains("O") || s.contains("X"), "toString doit contenir O/X");

    System.out.println("OK");
}

private static void testGrille_ActivationLigne() {
    System.out.println("\n-- testGrille_ActivationLigne --");

    GrilleDeJeu g = new GrilleDeJeu(10, 10);

    g.activerLigneDeCellules(2);

    // Ligne 2 allumée
    for (int j = 0; j < 10; j++) {
        assertCelluleAllumee(g, 2, j, "ligne 2 devrait être allumée");
    }
    // Autres lignes éteintes
    for (int i = 0; i < 10; i++) {
        if (i == 2) continue;
        for (int j = 0; j < 10; j++) {
            assertCelluleEteinte(g, i, j, "hors ligne 2 devrait être éteint");
        }
    }
    assertEquals(10, compterAllumees(g), "activer une ligne doit allumer 10 cellules");

    // Re-activer la même ligne -> revient à éteint
    g.activerLigneDeCellules(2);
    assertTrue(g.cellulesToutesEteintes(), "ré-activer la même ligne doit tout ré-éteindre");
    assertEquals(0, compterAllumees(g), "0 allumée après double activation de la même ligne");

    System.out.println("OK");
}

private static void testGrille_ActivationColonne() {
    System.out.println("\n-- testGrille_ActivationColonne --");

    GrilleDeJeu g = new GrilleDeJeu(10, 10);

    g.activerColonneDeCellules(7);

    // Colonne 7 allumée
    for (int i = 0; i < 10; i++) {
        assertCelluleAllumee(g, i, 7, "colonne 7 devrait être allumée");
    }
    // Autres colonnes éteintes
    for (int i = 0; i < 10; i++) {
        for (int j = 0; j < 10; j++) {
            if (j == 7) continue;
            assertCelluleEteinte(g, i, j, "hors colonne 7 devrait être éteint");
        }
    }
    assertEquals(10, compterAllumees(g), "activer une colonne doit allumer 10 cellules");

    // Re-activer la même colonne -> revient à éteint
    g.activerColonneDeCellules(7);
    assertTrue(g.cellulesToutesEteintes(), "ré-activer la même colonne doit tout ré-éteindre");
    assertEquals(0, compterAllumees(g), "0 allumée après double activation de la même colonne");

    System.out.println("OK");
}

private static void testGrille_ActivationDiagonales() {
    System.out.println("\n-- testGrille_ActivationDiagonales --");

    GrilleDeJeu g = new GrilleDeJeu(10, 10);

    // Diagonale descendante (i,i)
    g.activerDiagonaleDescendante();
    for (int i = 0; i < 10; i++) {
        assertCelluleAllumee(g, i, i, "diag descendante devrait être allumée");
    }
    assertEquals(10, compterAllumees(g), "diag descendante doit allumer 10 cellules");

    // Reset
    g.eteindreToutesLesCellules();
    assertTrue(g.cellulesToutesEteintes(), "après reset tout doit être éteint");

    // Diagonale montante (i, 9-i)
    g.activerDiagonaleMontante();
    for (int i = 0; i < 10; i++) {
        int j = 9 - i;
        assertCelluleAllumee(g, i, j, "diag montante devrait être allumée");
    }
    assertEquals(10, compterAllumees(g), "diag montante doit allumer 10 cellules");

    System.out.println("OK");
}

private static void testGrille_Melange_ZeroTour_EteintTout() {
    System.out.println("\n-- testGrille_Melange_ZeroTour_EteintTout --");

    GrilleDeJeu g = new GrilleDeJeu(10, 10);

    // On allume volontairement une ligne puis on mélange à 0 tour :
    g.activerLigneDeCellules(0);
    assertTrue(compterAllumees(g) == 10, "pré-condition: 10 allumées");

    g.melangerMatriceAleatoirement(0);

    // Doit éteindre toutes les cellules (car melanger appelle eteindreToutesLesCellules avant les tours)
    assertTrue(g.cellulesToutesEteintes(), "melanger(0) doit tout éteindre");
    assertEquals(0, compterAllumees(g), "0 allumée après melanger(0)");

    System.out.println("OK");
}

private static void testGrille_Melange_NTours_NePlantePas() {
    System.out.println("\n-- testGrille_Melange_NTours_NePlantePas --");

    GrilleDeJeu g = new GrilleDeJeu(10, 10);

    // On vérifie juste que ça s'exécute et que l'état est cohérent (sans imposer un résultat exact)
    g.melangerMatriceAleatoirement(10);

    int allumees = compterAllumees(g);
    assertTrue(allumees >= 0 && allumees <= 100, "nb de cellules allumées doit être entre 0 et 100");

    // cellulesToutesEteintes doit être cohérent avec le comptage
    boolean toutEteint = g.cellulesToutesEteintes();
    if (toutEteint) {
        assertEquals(0, allumees, "si tout éteint alors allumees=0");
    } else {
        assertTrue(allumees > 0, "si pas tout éteint alors allumees>0");
    }

    System.out.println("OK (allumées = " + allumees + ")");
}

}
