
import lightoff_nagidoligez_version_console.CelluleLumineuse;

public class TestsLightsOff {

    public static void main(String[] args) {
        System.out.println("=== TESTS LightOff (console) ===");

        testCelluleLumineuse();

        // TODO (étape 2) :
        // testGrille_Constructeur_ToString();
        // testGrille_ActivationLigneColonneDiagonales();
        // testGrille_Melange();

        // TODO (étape 3) :
        // testPartie_InitialiserPartie();
        // (lancerPartie() se teste “en vrai” en jouant)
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

}
