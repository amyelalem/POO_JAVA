package fr.univ.poo.tp1;

/**
 * Alias de {@link Fraction} maintenant une compatibilité directe avec l'exercice 2 du TD1,
 * qui nomme cette classe {@code Rationnel}.
 *
 * <p>{@code Rationnel} étend {@link Fraction} et redéfinit chaque opération
 * pour retourner des instances de {@code Rationnel} plutôt que de {@code Fraction},
 * ce qui préserve le type lors des opérations en chaîne.
 *
 * <p><strong>Hiérarchie complète :</strong>
 * {@code NombreRationnel} (abstraite) → {@code Fraction} → {@code Rationnel}.
 *
 * <p><strong>Usage :</strong> les étudiants peuvent utiliser indifféremment
 * {@code Fraction} ou {@code Rationnel} ; les deux sont des {@code NombreRationnel}.
 */
public class Rationnel extends Fraction {

    // -------------------------------------------------------------------------
    // Constructeurs
    // -------------------------------------------------------------------------

    /**
     * Construit un rationnel p/q.
     *
     * @param numerateur   numérateur
     * @param denominateur dénominateur (non nul)
     * @throws IllegalArgumentException si {@code denominateur == 0}
     */
    public Rationnel(int numerateur, int denominateur) {
        super(numerateur, denominateur);
    }

    /**
     * Construit un entier représenté comme rationnel.
     *
     * @param numerateur la valeur entière
     */
    public Rationnel(int numerateur) {
        super(numerateur, 1);
    }

    // -------------------------------------------------------------------------
    // Redéfinitions — retour du bon type
    // -------------------------------------------------------------------------

    @Override
    public Rationnel simplifier() {
        return new Rationnel(getNumerateur(), getDenominateur());
    }

    @Override
    public Rationnel somme(NombreRationnel autre) {
        Fraction res = super.somme(autre);
        return new Rationnel(res.getNumerateur(), res.getDenominateur());
    }

    @Override
    public Rationnel difference(NombreRationnel autre) {
        Fraction res = super.difference(autre);
        return new Rationnel(res.getNumerateur(), res.getDenominateur());
    }

    @Override
    public Rationnel produit(NombreRationnel autre) {
        Fraction res = super.produit(autre);
        return new Rationnel(res.getNumerateur(), res.getDenominateur());
    }

    @Override
    public Rationnel quotient(NombreRationnel autre) {
        Fraction res = super.quotient(autre);  // lève ArithmeticException si autre == 0
        return new Rationnel(res.getNumerateur(), res.getDenominateur());
    }

    @Override
    public Rationnel abs() {
        return new Rationnel(Math.abs(getNumerateur()), getDenominateur());
    }
}
