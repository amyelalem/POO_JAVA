# TP n°1 — Premiers pas en POO Java

**Module 176UD01 — Licence 3 Informatique — LIUM**

Ce dépôt contient le travail réalisé pour le TP n°1 de Programmation Orientée Objet
Java : prise en main de l'écosystème Maven/Git/GitLab, compréhension du modèle mémoire
Java, et modélisation des nombres rationnels (`NombreRationnel` / `Fraction` / `Rationnel`)
avec tests JUnit 5.

---

## Prérequis

| Outil | Version minimale | Vérification |
|-------|-----------------|--------------|
| JDK   | 17+             | `java -version` |
| Maven | 3.8+            | `mvn -version` |
| Git   | 2.x             | `git --version` |

---

## Compiler et lancer les tests

```bash
# Compilation seule
mvn clean compile

# Compilation + exécution des tests
mvn clean test
```

Résultat attendu : `BUILD SUCCESS — Tests run: N, Failures: 0, Errors: 0`

---

## Organisation du dépôt

```
tp1-rationnel-fraction/
├── pom.xml                              ← configuration Maven (JUnit 5.10.2, Java 17)
├── .gitignore                           ← exclut target/, .idea/, .vscode/, etc.
├── README.md                            ← ce fichier
├── VALIDATION.md                        ← suivi de validation et checklist
├── IA.md                                ← déclaration d'usage de l'IA
└── src/
    ├── main/java/fr/univ/poo/tp1/
    │   ├── NombreRationnel.java         ← classe abstraite (PGCD, normalisation, Comparable)
    │   ├── Fraction.java                ← extends NombreRationnel (opérations arithmétiques)
    │   ├── Rationnel.java               ← extends Fraction (compatibilité TD1)
    │   └── ExplorationMemoire.java      ← démonstrations mémoire (Ex.4–8)
    └── test/java/fr/univ/poo/tp1/
        └── FractionTest.java            ← 13 tests JUnit 5 (création, opérations, polymorphisme)
```

---

## Hiérarchie des classes

```
NombreRationnel  (abstraite, implements Comparable<NombreRationnel>)
│   pgcd(), getNumerateur(), getDenominateur(), toDouble()
│   equals(), hashCode(), toString(), compareTo()
│   abstract: simplifier(), somme(), difference(), produit(), quotient(), abs()
│
└── Fraction  (extends NombreRationnel)
    │   Implémente toutes les méthodes abstraites
    │   Retourne des instances de Fraction
    │
    └── Rationnel  (extends Fraction)
        Redéfinit chaque opération pour retourner des instances de Rationnel
```

---

## Points pédagogiques clés

- **Normalisation du signe** : le dénominateur est toujours rendu positif dans le constructeur de `NombreRationnel`.
- **Réduction par le PGCD** : toute fraction est automatiquement simplifiée à la construction.
- **`compareTo` en `long`** : le produit croisé est calculé en `long` pour éviter le débordement de `int`.
- **Immuabilité** : les champs de `NombreRationnel` sont `final` — aucune opération ne modifie l'objet existant.
- **Dispatch dynamique** : `NombreRationnel nr = new Fraction(1,2); nr.abs()` appelle `Fraction.abs()`.

---

## Commandes Git utiles

```bash
git status                          # état du dépôt
git log --oneline                   # historique compact
git add src/ pom.xml README.md      # ajouter des fichiers
git commit -m "feat: message clair" # créer un commit
git push origin main                # pousser vers GitLab
```
