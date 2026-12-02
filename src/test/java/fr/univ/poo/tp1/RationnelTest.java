package fr.univ.poo.tp1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour {@link Rationnel}.
 *
 * <p>Vérifie que {@code Rationnel} hérite correctement de {@link Fraction}
 * et retourne des instances de {@code Rationnel} pour chaque opération.
 * Les tests de base (normalisation, opérations, comparaison) sont couverts
 * par {@link FractionTest} ; ce fichier se concentre sur les spécificités
 * de {@code Rationnel}.
 */
@DisplayName("Tests de Rationnel (compatibilité TD1)")
class RationnelTest {

    // -------------------------------------------------------------------------
    // Héritage et type de retour
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("Rationnel est une Fraction et un NombreRationnel")
    void testHeritage() {
        Rationnel r = new Rationnel(1, 2);
        assertInstanceOf(Fraction.class,         r, "Rationnel doit être une Fraction");
        assertInstanceOf(NombreRationnel.class,  r, "Rationnel doit être un NombreRationnel");
    }

    @Test
    @DisplayName("somme() retourne un Rationnel")
    void testSommeRetourneRationnel() {
        Rationnel a = new Rationnel(1, 2);
        Rationnel b = new Rationnel(1, 3);
        NombreRationnel r = a.somme(b);
        assertInstanceOf(Rationnel.class, r, "somme() doit retourner un Rationnel");
        assertEquals(new Rationnel(5, 6), r);
    }

    @Test
    @DisplayName("difference() retourne un Rationnel")
    void testDifferenceRetourneRationnel() {
        NombreRationnel r = new Rationnel(3, 4).difference(new Rationnel(1, 4));
        assertInstanceOf(Rationnel.class, r);
        assertEquals(new Rationnel(1, 2), r);
    }

    @Test
    @DisplayName("produit() retourne un Rationnel")
    void testProduitRetourneRationnel() {
        NombreRationnel r = new Rationnel(2, 3).produit(new Rationnel(3, 4));
        assertInstanceOf(Rationnel.class, r);
        assertEquals(new Rationnel(1, 2), r);
    }

    @Test
    @DisplayName("quotient() retourne un Rationnel")
    void testQuotientRetourneRationnel() {
        NombreRationnel r = new Rationnel(1, 2).quotient(new Rationnel(1, 4));
        assertInstanceOf(Rationnel.class, r);
        assertEquals(new Rationnel(2, 1), r);
    }

    @Test
    @DisplayName("abs() retourne un Rationnel")
    void testAbsRetourneRationnel() {
        NombreRationnel r = new Rationnel(-3, 4).abs();
        assertInstanceOf(Rationnel.class, r);
        assertEquals(new Rationnel(3, 4), r);
    }

    // -------------------------------------------------------------------------
    // Normalisation (délégation à NombreRationnel via Fraction)
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("6/4 est simplifié en 3/2")
    void testSimplification() {
        Rationnel r = new Rationnel(6, 4);
        assertEquals(3, r.getNumerateur());
        assertEquals(2, r.getDenominateur());
    }

    @Test
    @DisplayName("3/-4 est normalisé en -3/4")
    void testNormalisationSigne() {
        Rationnel r = new Rationnel(3, -4);
        assertEquals(-3, r.getNumerateur());
        assertEquals(4,  r.getDenominateur());
    }

    @Test
    @DisplayName("Dénominateur nul lève IllegalArgumentException")
    void testDenominateurNul() {
        assertThrows(IllegalArgumentException.class, () -> new Rationnel(1, 0));
    }

    @Test
    @DisplayName("Division par zéro lève ArithmeticException")
    void testDivisionParZero() {
        assertThrows(ArithmeticException.class,
            () -> new Rationnel(1, 2).quotient(new Rationnel(0, 1)));
    }

    // -------------------------------------------------------------------------
    // equals, hashCode, toString
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("2/4 equals 1/2 après simplification")
    void testEquals() {
        assertEquals(new Rationnel(1, 2), new Rationnel(2, 4));
    }

    @Test
    @DisplayName("hashCode cohérent avec equals")
    void testHashCode() {
        assertEquals(new Rationnel(1, 2).hashCode(), new Rationnel(2, 4).hashCode());
    }

    @Test
    @DisplayName("toString affiche p/q ou p si dénominateur 1")
    void testToString() {
        assertEquals("1/2", new Rationnel(1, 2).toString());
        assertEquals("3",   new Rationnel(6, 2).toString());
    }

    // -------------------------------------------------------------------------
    // compareTo
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("compareTo : 1/3 < 1/2, 1/2 == 2/4, 1/2 > 1/3")
    void testCompareTo() {
        Rationnel demi  = new Rationnel(1, 2);
        Rationnel tiers = new Rationnel(1, 3);
        assertTrue(tiers.compareTo(demi)  < 0);
        assertTrue(demi.compareTo(tiers)  > 0);
        assertEquals(0, demi.compareTo(new Rationnel(2, 4)));
    }
}
