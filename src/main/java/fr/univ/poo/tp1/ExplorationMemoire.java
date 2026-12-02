package fr.univ.poo.tp1;

/**
 * Classe de démonstration pour les exercices 4 à 8 du TP1.
 *
 * <p>Chaque méthode statique illustre un aspect du modèle mémoire Java.
 * Exécutez {@link #main(String[])} pour afficher toutes les démonstrations.
 */
public class ExplorationMemoire {

    // -------------------------------------------------------------------------
    // Ex.4 — Primitif vs Référence
    // -------------------------------------------------------------------------

    /**
     * Illustre la différence entre variable primitive et référence d'objet.
     *
     * <pre>
     * Stack          Heap
     * ─────          ────
     * x  = 42        (rien — int est directement dans la stack)
     * f1 ──────────► Fraction{1,2}
     * f2 ──────────► Fraction{2,4} → normalisé en Fraction{1,2}
     * </pre>
     */
    public static void primitifEtReference() {
        System.out.println("=== Ex.4 — Primitif vs Référence ===");

        int x = 42;              // STACK : valeur directe
        double d = 3.14;         // STACK : valeur directe

        Fraction f1 = new Fraction(1, 2);  // STACK : f1 = référence → HEAP : Fraction{1,2}
        Fraction f2 = new Fraction(2, 4);  // HEAP : Fraction{2,4} → normalisé en Fraction{1,2}

        System.out.println("x = " + x + " (primitif, dans la stack)");
        System.out.println("d = " + d + " (primitif, dans la stack)");
        System.out.println("f1 = " + f1 + " (référence dans la stack → objet sur le heap)");
        System.out.println("f2 = " + f2 + " (2/4 simplifié en 1/2 par le constructeur)");
        System.out.println();

        // == compare les références (adresses mémoire), pas le contenu
        System.out.println("f1 == f2 : " + (f1 == f2));         // false — deux objets distincts
        System.out.println("f1.equals(f2) : " + f1.equals(f2)); // true — même contenu après simplification
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // Ex.5 — Partage de référence
    // -------------------------------------------------------------------------

    /**
     * Illustre le partage de référence et l'intérêt de l'immuabilité.
     *
     * <p>Comme {@link Fraction} est immuable (champs {@code final}),
     * toute opération retourne une nouvelle instance — aucun effet de bord.
     */
    public static void partageDeReference() {
        System.out.println("=== Ex.5 — Partage de référence ===");

        Fraction a = new Fraction(1, 2);
        Fraction b = a;  // b reçoit la MÊME référence — un seul objet sur le heap

        System.out.println("a = " + a + "  |  b = " + b);
        System.out.println("a == b (même objet ?) : " + (a == b));  // true

        // Fraction est immuable : somme() retourne un NOUVEL objet
        Fraction c = a.somme(new Fraction(1, 3));
        System.out.println("c = a.somme(1/3) = " + c);              // 5/6
        System.out.println("a inchangé : " + a);                    // 1/2
        System.out.println("a == b toujours : " + (a == b));        // true

        b = new Fraction(3, 4);  // b pointe maintenant vers un AUTRE objet
        System.out.println("Après b = new Fraction(3,4) :");
        System.out.println("a = " + a + "  |  b = " + b);
        System.out.println("a == b : " + (a == b));                 // false
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // Ex.6 — String pool
    // -------------------------------------------------------------------------

    /**
     * Illustre le comportement du String pool.
     *
     * <ul>
     *   <li>Littéraux identiques → même objet dans le pool ({@code ==} vrai).</li>
     *   <li>{@code new String(...)} → objet distinct hors du pool ({@code ==} faux).</li>
     *   <li>{@code intern()} ramène la chaîne dans le pool.</li>
     * </ul>
     */
    public static void stringPool() {
        System.out.println("=== Ex.6 — String pool ===");

        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");  // objet distinct, hors pool

        System.out.println("s1 == s2 (deux littéraux) : "    + (s1 == s2));          // true
        System.out.println("s1 == s3 (littéral vs new) : "   + (s1 == s3));          // false
        System.out.println("s1.equals(s3) (contenu) : "      + s1.equals(s3));       // true
        System.out.println("s1 == s3.intern() (après intern): " + (s1 == s3.intern())); // true

        System.out.println();
        System.out.println("Règle absolue : comparez TOUJOURS des String avec equals(), jamais avec ==.");
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // Ex.7 — Récursion contrôlée
    // -------------------------------------------------------------------------

    /**
     * Méthode récursive bornée pour illustrer l'empilement des frames.
     *
     * <p>Chaque appel ajoute un frame sur la stack.
     * Avec une profondeur trop grande, la JVM lève un {@link StackOverflowError}.
     *
     * @param profondeur profondeur d'appel courante (diminue à chaque récursion)
     */
    public static void recursionControlee(int profondeur) {
        if (profondeur <= 0) return;              // cas de base — frame dépilé
        recursionControlee(profondeur - 1);       // appel récursif — nouveau frame
    }

    // -------------------------------------------------------------------------
    // Ex.8 — Éligibilité au Garbage Collector
    // -------------------------------------------------------------------------

    /**
     * Illustre quand un objet devient éligible au GC.
     *
     * <p>{@code System.gc()} est une <em>suggestion</em> à la JVM, pas un ordre.
     * Il ne garantit ni le moment ni l'exécution de la collecte.
     */
    public static void eligibiliteGC() {
        System.out.println("=== Ex.8 — Garbage Collection ===");

        Fraction temporaire = new Fraction(3, 5);
        System.out.println("Objet créé : " + temporaire);

        temporaire = null;   // l'objet Fraction{3,5} n'est plus joignable → éligible au GC
        System.out.println("temporaire = null → Fraction{3,5} est ÉLIGIBLE au GC.");
        System.out.println("System.gc() est une suggestion — aucune garantie de timing.");
        System.gc();         // suggestion seulement
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // main
    // -------------------------------------------------------------------------

    /**
     * Point d'entrée : exécute toutes les démonstrations.
     *
     * @param args arguments (non utilisés)
     */
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════╗");
        System.out.println("║   TP1 POO Java — Exploration mémoire (Ex.4–8)   ║");
        System.out.println("╚═══════════════════════════════════════════════════╝");
        System.out.println();

        primitifEtReference();
        partageDeReference();
        stringPool();

        System.out.println("=== Ex.7 — Récursion contrôlée (profondeur 10 000) ===");
        recursionControlee(10_000);
        System.out.println("Récursion à profondeur 10 000 terminée sans erreur.");
        System.out.println("(Essayez 500 000 pour observer le StackOverflowError)");
        System.out.println();

        eligibiliteGC();
    }
}
