package lightoff_nagidoligez_version_console;

public class CelluleLumineuse {
 /**
 * Représente une cellule lumineuse (allumée/éteinte).
 * true = allumée, false = éteinte.
 */

    /** Etat de la cellule : true allumée, false éteinte */
    private boolean etat;

    /**
     * Constructeur par défaut : cellule éteinte.
     */
    public CelluleLumineuse() {
        this.etat = false;
    }

    /**
     * Inverse l'état de la cellule (toggle).
     * Si allumée -> éteinte, si éteinte -> allumée.
     */
    public void activerCellule() {
        this.etat = !this.etat;
    }

    /**
     * Force l'état à éteint (false).
     */
    public void eteindreCellule() {
        this.etat = false;
    }

    /**
     * @return true si la cellule est éteinte, false sinon.
     */
    public boolean estEteint() {
        return this.etat == false;
    }

    /**
     * @return l'état brut : true (allumée) / false (éteinte)
     */
    public boolean getEtat() {
        return this.etat;
    }

    /**
     * Affichage lisible : "X" si allumée, "O" si éteinte.
     * @return 
     */
    @Override
    public String toString() {
        return this.etat ? "X" : "O";
    }
}
