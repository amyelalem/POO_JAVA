package fr.univ.poo.tp1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour {@link Fraction} (et indirectement {@link NombreRationnel}).
 *
 * <p>Couvre : création, normalisation du signe, dénominateur nul, simplification,
 * opérations arithmétiques, division par zéro, égalité/hashCode/toString,
 * valeur absolue et comparaison.
 *
 * <p>Chaque test est <strong>indépendant</strong> :
 * l'état partagé ({@code demi}, {@code tiers}) est réinitialisé par {@code @BeforeEach}.
 */
@DisplayName("Tests de Fraction et NombreRationnel")
class FractionTest {

    private Fraction demi;
    private Fraction tiers;

    @BeforeEach
    void initialiser() {
        demi  = new Fraction(1, 2);
        tiers = new Fraction(1, 3);
    }

    // -------------------------------------------------------------------------
    // Création et normalisation
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("Création et normalisation du signe : 2/-4 → -1/2")
    void creationEtNormalisationSigne() {
        Fraction f = new Fraction(2, -4);
        assertAll(
            () -> assertEquals(-1,  f.getNumerateur(),   "numérateur normalisé"),
            () -> assertEquals(2,   f.getDenominateur(), "dénominateur positif"),
            () -> assertEquals(-0.5, f.toDouble(), 1e-9, "valeur décimale")
        );
    }

    @Test
    @DisplayName("Dénominateur nul lève IllegalArgumentException")
    void denominateurNulLeveException() {
        assertThrows(IllegalArgumentException.class,
            () -> new Fraction(1, 0));
    }

    @Test
    @DisplayName("Fraction déjà réduite reste inchangée : 1/2 → 1/2")
    void fractionDejaReduite() {
        assertEquals(1, demi.getNumerateur());
        assertEquals(2, demi.getDenominateur());
    }

    // -------------------------------------------------------------------------
    // Simplification
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("Simplification de 6/8 → 3/4")
    void simplificationFraction() {
        Fraction f = new Fraction(6, 8).simplifier();
        assertAll(
            () -> assertEquals(3, f.getNumerateur()),
            () -> assertEquals(4, f.getDenominateur())
        );
    }

    @Test
    @DisplayName("Simplification de -4/-6 → 2/3 (double négatif normalisé)")
    void simplificationDoubleNegatif() {
        Fraction f = new Fraction(-4, -6);
        assertEquals(2, f.getNumerateur());
        assertEquals(3, f.getDenominateur());
    }

    // -------------------------------------------------------------------------
    // Opérations arithmétiques
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("Addition : 1/2 + 1/3 = 5/6")
    void additionFractions() {
        Fraction resultat = demi.somme(tiers);
        assertEquals(new Fraction(5, 6), resultat);
        assertNotSame(demi, resultat, "somme() doit retourner une nouvelle instance");
    }

    @Test
    @DisplayName("Soustraction : 1/2 - 1/3 = 1/6")
    void soustractionFractions() {
        assertEquals(new Fraction(1, 6), demi.difference(tiers));
    }

    @Test
    @DisplayName("Multiplication : 1/2 * 1/3 = 1/6")
    void multiplicationFractions() {
        assertEquals(new Fraction(1, 6), demi.produit(tiers));
    }

    @Test
    @DisplayName("Division : 1/2 / 1/3 = 3/2")
    void divisionFractions() {
        assertEquals(new Fraction(3, 2), demi.quotient(tiers));
    }

    @Test
    @DisplayName("Division par zéro lève ArithmeticException")
    void divisionParZeroLeveException() {
        assertThrows(ArithmeticException.class,
            () -> demi.quotient(new Fraction(0, 1)));
    }

    // -------------------------------------------------------------------------
    // equals, hashCode, toString
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("Égalité, hashCode cohérent et toString")
    void egaliteHashCodeEtToString() {
        Fraction equivalent = new Fraction(2, 4);  // réduit en 1/2

        assertInstanceOf(NombreRationnel.class, equivalent,
            "Fraction doit être un NombreRationnel");
        assertEquals(demi, equivalent,
            "1/2 et 2/4 doivent être equals après simplification");
        assertEquals(demi.hashCode(), equivalent.hashCode(),
            "hashCode doit être cohérent avec equals");
        assertEquals("1/2", demi.toString());
        assertEquals("3",   new Fraction(6, 2).toString(),
            "dénominateur 1 → afficher uniquement le numérateur");
    }

    @Test
    @DisplayName("== compare les références, equals compare le contenu")
    void referencesVsContenu() {
        Fraction f1 = new Fraction(1, 2);
        Fraction f2 = new Fraction(1, 2);
        assertFalse(f1 == f2,     "deux objets distincts → == false");
        assertTrue(f1.equals(f2), "même contenu → equals true");
    }

    // -------------------------------------------------------------------------
    // Valeur absolue et comparaison
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("Valeur absolue : abs(-3/4) = 3/4")
    void valeurAbsolue() {
        Fraction negatif = new Fraction(-3, 4);
        assertEquals(new Fraction(3, 4), negatif.abs());
    }

    @Test
    @DisplayName("compareTo : 1/3 < 1/2 < 1/2")
    void comparaison() {
        assertAll(
            () -> assertTrue(tiers.compareTo(demi) < 0,  "1/3 < 1/2"),
            () -> assertTrue(demi.compareTo(tiers) > 0,  "1/2 > 1/3"),
            () -> assertEquals(0, demi.compareTo(new Fraction(2, 4)), "1/2 == 2/4")
        );
    }

    // -------------------------------------------------------------------------
    // Polymorphisme
    // -------------------------------------------------------------------------

    @Test
    @DisplayName("Une Fraction est bien un NombreRationnel (instanceof)")
    void polymorphisme() {
        NombreRationnel nr = new Fraction(2, 3);
        assertInstanceOf(Fraction.class, nr);
        // dispatch dynamique : nr.abs() appelle Fraction.abs()
        NombreRationnel abs = nr.abs();
        assertInstanceOf(Fraction.class, abs,
            "abs() sur une Fraction doit retourner une Fraction");
    }
}
