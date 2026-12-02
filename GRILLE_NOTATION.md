# Grille de notation — TP 1 POO Java

**Module :** 176UD01 — Programmation Orientée Objet Java  
**TP :** TP 1 — Premiers pas en POO Java  
**Total : 20 points**

---

## 1. Environnement, Maven et GitLab (4 pts)

| Critère | Points | Commentaire |
|---------|--------|-------------|
| Dépôt GitLab créé et correctement nommé (`TP_<NomPrenom>_POOJava`), visibilité Private | 1 pt | |
| Enseignant invité (rôle Developer ou Maintainer) | 0,5 pt | |
| `mvn clean test` → `BUILD SUCCESS`, 0 Failures, 0 Errors | 1 pt | |
| `.gitignore` correct (`target/` absent du dépôt) | 0,5 pt | |
| Au moins 3 commits significatifs dans l'historique Git | 1 pt | |

---

## 2. Qualité du code Java (4 pts)

| Critère | Points | Commentaire |
|---------|--------|-------------|
| Classes Java dans le bon package (`fr.univ.poo.tp1`) | 0,5 pt | |
| Nommage cohérent (conventions Java), pas de duplication | 1 pt | |
| Javadoc présente et exacte sur toutes les méthodes publiques | 1,5 pt | |
| `equals` et `hashCode` cohérents (deux objets `equals` → même `hashCode`) | 1 pt | |

---

## 3. Gestion de la mémoire (4 pts)

| Critère | Points | Commentaire |
|---------|--------|-------------|
| Tableau stack/heap correct (Ex.4) | 1 pt | |
| Schémas avant/après modification de référence (Ex.5) | 1 pt | |
| String pool expliqué, 6 sorties correctement prédites (Ex.6) | 1 pt | |
| GC et éligibilité distingués ; `StackOverflowError` observé et expliqué (Ex.7, 8) | 1 pt | |

---

## 4. Classe `Rationnel` / `Fraction` (4 pts)

| Critère | Points | Commentaire |
|---------|--------|-------------|
| **Constructeur, attributs privés, dénominateur non nul** — constructeur `NombreRationnel(int, int)`, champs `final`, `IllegalArgumentException` si dénominateur nul | 1 pt | |
| **PGCD, normalisation du signe, forme irréductible** — algorithme d'Euclide correct, dénominateur toujours > 0, fraction réduite dès la construction | 1 pt | |
| **Opérations arithmétiques et gestion des erreurs** — `somme`, `difference`, `produit`, `quotient`, `abs`, `compareTo` corrects ; `ArithmeticException` si division par zéro | 1 pt | |
| **`equals`, `hashCode`, `toString` et Javadoc exacte** — `equals`/`hashCode` cohérents, `toString` retourne `p/q` ou `p`, Javadoc complète avec `@param`, `@return`, `@throws` | 1 pt | |

---

## 5. Tests JUnit 5 (2 pts)

| Critère | Points | Commentaire |
|---------|--------|-------------|
| Au moins 5 tests supplémentaires dans `FractionTest` ou `RationnelTest`, noms explicites (`@DisplayName`), tests indépendants | 1 pt | |
| Cas normaux **et** cas d'erreur couverts (`IllegalArgumentException`, `ArithmeticException`) | 1 pt | |

---

## 6. Validation orale et compréhension (2 pts)

| Critère | Points | Commentaire |
|---------|--------|-------------|
| Explications fluides sur stack/heap, PGCD, héritage, dispatch dynamique | 1 pt | |
| Démonstration `Fraction` réussie ; `IA.md` honnête et complet | 1 pt | |

---

## Pénalités éventuelles

| Pénalité | Points retirés |
|----------|----------------|
| `target/` versionné dans Git | −1 pt |
| `IA.md` absent ou non complété | −1 pt |
| Dépôt GitLab public | −1 pt |

---

## Barème indicatif

| Note / 20 | Interprétation |
|-----------|----------------|
| 18 – 20   | Excellent : maîtrise complète, explications fluides, Javadoc exacte |
| 14 – 17   | Bien : quelques lacunes mineures |
| 10 – 13   | Passable : bases acquises, compréhension partielle |
| < 10      | Insuffisant : lacunes importantes |
