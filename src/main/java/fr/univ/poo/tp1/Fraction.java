package fr.univ.poo.tp1;

import java.util.Objects;

/**
 * Représente une fraction mathématique p/q.
 *
 * <p>Hérite de {@link NombreRationnel} (normalisation du signe, réduction par le PGCD,
 * {@code equals}/{@code hashCode}/{@code toString}, {@code compareTo}).
 * Implémente les opérations arithmétiques en retournant des instances de {@code Fraction}.
 *
 * <h2>Lien pédagogique — TD2</h2>
 * <ul>
 *   <li>Ex.1 (Réutilisation par héritage) : {@code Fraction extends NombreRationnel}.</li>
 *   <li>Ex.3 (Héritage et constructeurs) : le constructeur appelle {@code super(n, d)}
 *       pour déléguer l'initialisation à la classe mère.</li>
 * </ul>
 */
public class Fraction extends NombreRationnel {

    // -------------------------------------------------------------------------
    // Constructeurs
    // -------------------------------------------------------------------------

    /**
     * Construit une fraction p/q.
     *
     * <p>Délègue la normalisation (signe, PGCD) à {@link NombreRationnel}.
     *
     * @param numerateur   numérateur
     * @param denominateur dénominateur (non nul)
     * @throws IllegalArgumentException si {@code denominateur == 0}
     */
    public Fraction(int numerateur, int denominateur) {
        super(numerateur, denominateur);
    }

    /**
     * Construit un entier représenté comme fraction (dénominateur = 1).
     *
     * @param numerateur la valeur entière
     */
    public Fraction(int numerateur) {
        super(numerateur, 1);
    }

    // -------------------------------------------------------------------------
    // Méthodes abstraites héritées
    // -------------------------------------------------------------------------

    /**
     * Retourne cette fraction dans sa forme irréductible.
     *
     * <p>La réduction est déjà effectuée par le constructeur :
     * cette méthode retourne simplement une nouvelle instance avec les mêmes valeurs.
     *
     * @return fraction irréductible équivalente
     */
    @Override
    public Fraction simplifier() {
        return new Fraction(getNumerateur(), getDenominateur());
    }

    /**
     * Retourne {@code this + autre}.
     *
     * @param autre l'autre nombre rationnel (non {@code null})
     * @return une nouvelle {@code Fraction} représentant la somme
     */
    @Override
    public Fraction somme(NombreRationnel autre) {
        Objects.requireNonNull(autre, "L'autre rationnel ne peut pas être null.");
        int num = getNumerateur() * autre.getDenominateur()
                + autre.getNumerateur() * getDenominateur();
        int den = getDenominateur() * autre.getDenominateur();
        return new Fraction(num, den);
    }

    /**
     * Retourne {@code this - autre}.
     *
     * @param autre l'autre nombre rationnel (non {@code null})
     * @return une nouvelle {@code Fraction} représentant la différence
     */
    @Override
    public Fraction difference(NombreRationnel autre) {
        Objects.requireNonNull(autre, "L'autre rationnel ne peut pas être null.");
        int num = getNumerateur() * autre.getDenominateur()
                - autre.getNumerateur() * getDenominateur();
        int den = getDenominateur() * autre.getDenominateur();
        return new Fraction(num, den);
    }

    /**
     * Retourne {@code this * autre}.
     *
     * @param autre l'autre nombre rationnel (non {@code null})
     * @return une nouvelle {@code Fraction} représentant le produit
     */
    @Override
    public Fraction produit(NombreRationnel autre) {
        Objects.requireNonNull(autre, "L'autre rationnel ne peut pas être null.");
        return new Fraction(
            getNumerateur()   * autre.getNumerateur(),
            getDenominateur() * autre.getDenominateur()
        );
    }

    /**
     * Retourne {@code this / autre}.
     *
     * @param autre l'autre nombre rationnel (non {@code null} et non nul)
     * @return une nouvelle {@code Fraction} représentant le quotient
     * @throws ArithmeticException si {@code autre} est nul (numérateur == 0)
     */
    @Override
    public Fraction quotient(NombreRationnel autre) {
        Objects.requireNonNull(autre, "L'autre rationnel ne peut pas être null.");
        if (autre.getNumerateur() == 0) {
            throw new ArithmeticException("Division par zéro impossible.");
        }
        return new Fraction(
            getNumerateur()   * autre.getDenominateur(),
            getDenominateur() * autre.getNumerateur()
        );
    }

    /**
     * Retourne la valeur absolue de cette fraction.
     *
     * @return {@code |this|}
     */
    @Override
    public Fraction abs() {
        return new Fraction(Math.abs(getNumerateur()), getDenominateur());
    }
}
