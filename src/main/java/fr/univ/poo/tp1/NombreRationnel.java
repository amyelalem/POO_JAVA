package fr.univ.poo.tp1;

import java.util.Objects;

/**
 * Classe abstraite représentant un nombre rationnel p/q.
 *
 * <p>Elle factorise la logique commune à toute fraction :
 * <ul>
 *   <li>Normalisation du signe (dénominateur toujours positif).</li>
 *   <li>Réduction par le PGCD (forme irréductible).</li>
 *   <li>Accesseurs, conversion {@code toDouble()}, comparaison,
 *       {@code equals}, {@code hashCode}, {@code toString}.</li>
 * </ul>
 *
 * <p><strong>Lien pédagogique :</strong>
 * <ul>
 *   <li>TD2 Ex.2 (Factorisation) : le code commun est remonté ici.</li>
 *   <li>TD2 Ex.3 (Héritage et constructeurs) : {@link Fraction} appelle
 *       {@code super(numerateur, denominateur)}.</li>
 *   <li>TD2 Ex.4 (Polymorphisme) : {@code NombreRationnel nr = new Fraction(1, 2)}
 *       illustre le dispatch dynamique.</li>
 * </ul>
 *
 * <p><strong>Précision sur {@code compareTo} :</strong>
 * le produit croisé est calculé en {@code long} pour éviter le débordement
 * de {@code int} sur les grandes valeurs.
 */
public abstract class NombreRationnel implements Comparable<NombreRationnel> {

    private final int numerateur;
    private final int denominateur;   // toujours > 0 après normalisation

    // -------------------------------------------------------------------------
    // Constructeur
    // -------------------------------------------------------------------------

    /**
     * Construit un nombre rationnel p/q, normalisé et simplifié.
     *
     * <ul>
     *   <li>Le dénominateur est rendu strictement positif (le signe passe au numérateur).</li>
     *   <li>La fraction est réduite par le PGCD.</li>
     * </ul>
     *
     * @param numerateur   numérateur (peut être négatif ou nul)
     * @param denominateur dénominateur (non nul)
     * @throws IllegalArgumentException si {@code denominateur == 0}
     */
    protected NombreRationnel(int numerateur, int denominateur) {
        if (denominateur == 0) {
            throw new IllegalArgumentException("Le dénominateur ne peut pas être nul.");
        }
        // Normalisation du signe : dénominateur toujours positif
        int signe     = denominateur < 0 ? -1 : 1;
        int numSigne  = numerateur * signe;
        int denPositif = Math.abs(denominateur);
        // Réduction par le PGCD
        int g = pgcd(numSigne, denPositif);
        this.numerateur   = numSigne  / g;
        this.denominateur = denPositif / g;
    }

    // -------------------------------------------------------------------------
    // Accesseurs
    // -------------------------------------------------------------------------

    /**
     * Retourne le numérateur (peut être négatif ou nul).
     *
     * @return numérateur après normalisation
     */
    public int getNumerateur()   { return numerateur;   }

    /**
     * Retourne le dénominateur (toujours &gt; 0).
     *
     * @return dénominateur après normalisation
     */
    public int getDenominateur() { return denominateur; }

    // -------------------------------------------------------------------------
    // Conversion
    // -------------------------------------------------------------------------

    /**
     * Retourne la valeur en virgule flottante la plus proche.
     *
     * @return {@code (double) numerateur / denominateur}
     */
    public double toDouble() {
        return (double) numerateur / denominateur;
    }

    // -------------------------------------------------------------------------
    // PGCD — utilitaire statique
    // -------------------------------------------------------------------------

    /**
     * Calcule le PGCD de deux entiers par l'algorithme d'Euclide.
     *
     * <p>Les valeurs absolues sont utilisées pour supporter les négatifs.
     * Retourne 1 si les deux valeurs sont nulles (cas dégénéré).
     *
     * @param a premier entier
     * @param b deuxième entier
     * @return PGCD de |a| et |b|, ou 1 si les deux sont nuls
     */
    public static int pgcd(int a, int b) {
        int x = Math.abs(a);
        int y = Math.abs(b);
        while (y != 0) {
            int reste = x % y;
            x = y;
            y = reste;
        }
        return x == 0 ? 1 : x;
    }

    // -------------------------------------------------------------------------
    // Méthodes abstraites — à implémenter dans les sous-classes
    // -------------------------------------------------------------------------

    /** Retourne une instance dans sa forme irréductible (peut retourner {@code this} si déjà réduite). */
    public abstract NombreRationnel simplifier();

    /** Retourne {@code this + autre}. */
    public abstract NombreRationnel somme(NombreRationnel autre);

    /** Retourne {@code this - autre}. */
    public abstract NombreRationnel difference(NombreRationnel autre);

    /** Retourne {@code this * autre}. */
    public abstract NombreRationnel produit(NombreRationnel autre);

    /** Retourne {@code this / autre}. */
    public abstract NombreRationnel quotient(NombreRationnel autre);

    /** Retourne la valeur absolue de ce nombre rationnel. */
    public abstract NombreRationnel abs();

    // -------------------------------------------------------------------------
    // Comparable — comparaison par produit croisé en long
    // -------------------------------------------------------------------------

    /**
     * Compare ce nombre rationnel à {@code autre}.
     *
     * <p>Le produit croisé est calculé en {@code long} pour éviter le débordement
     * de {@code int} lorsque les numérateurs ou dénominateurs sont grands.
     *
     * @param autre l'autre nombre rationnel (non {@code null})
     * @return entier négatif si {@code this < autre}, nul si égaux, positif si {@code this > autre}
     */
    @Override
    public int compareTo(NombreRationnel autre) {
        Objects.requireNonNull(autre, "L'autre rationnel ne peut pas être null.");
        long gauche = (long) this.numerateur   * autre.denominateur;
        long droite = (long) autre.numerateur  * this.denominateur;
        return Long.compare(gauche, droite);
    }

    // -------------------------------------------------------------------------
    // equals, hashCode, toString
    // -------------------------------------------------------------------------

    /**
     * Deux nombres rationnels sont égaux s'ils ont le même numérateur et le même
     * dénominateur après normalisation et réduction.
     *
     * <p><strong>Cohérence avec {@code hashCode} :</strong> deux fractions
     * mathématiquement égales (ex. {@code 2/4} et {@code 1/2}) sont réduites
     * en {@code 1/2} dès la construction, donc ont bien le même {@code hashCode}.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NombreRationnel that)) return false;
        return numerateur == that.numerateur && denominateur == that.denominateur;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numerateur, denominateur);
    }

    /**
     * Représentation sous la forme {@code p/q},
     * ou simplement {@code p} si le dénominateur vaut 1.
     *
     * @return représentation textuelle
     */
    @Override
    public String toString() {
        return denominateur == 1
            ? Integer.toString(numerateur)
            : numerateur + "/" + denominateur;
    }
}
