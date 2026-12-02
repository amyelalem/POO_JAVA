# Suivi et validation — TP n°1 (Premiers pas en POO Java)

## Identification

- **Étudiant(e)** : `<Prénom Nom>`
- **Dépôt GitLab** : `https://gitlab.univ.fr/<username>/TP_<NomPrenom>_POOJava.git`
- **Versions vérifiées** :
  - Java : *(sortie de `java -version`)*
  - Maven : *(sortie de `mvn -version`)*
  - Git : *(sortie de `git --version`)*

---

## État d'avancement des exercices

- [ ] Ex. 1 — Vérification de l'environnement
- [ ] Ex. 2 — Cloner, compiler et explorer le projet Maven
- [ ] Ex. 3 — Créer son dépôt GitLab personnel
- [ ] Ex. 4 — Primitif, référence, heap et première classe Fraction
- [ ] Ex. 5 — Partage de référence et immuabilité
- [ ] Ex. 6 — String pool — `==` vs `equals()`
- [ ] Ex. 7 — Stack, frames et récursion — `StackOverflowError`
- [ ] Ex. 8 — Garbage Collection et éligibilité
- [ ] Ex. 9 — Lire, comprendre et écrire des tests JUnit 5
- [ ] Ex. 10 — Synthèse : classe `Rationnel` (TD1 Ex.2)
- [ ] Ex. 11 — Synthèse : hiérarchie `NombreRationnel` → `Fraction` (TD2 Ex.1–3)

---

## Checklist avant appel enseignant

- [ ] `mvn clean test` → `BUILD SUCCESS`, 0 Failures, 0 Errors
- [ ] Dépôt nommé `TP_<NomPrenom>_POOJava`, visibilité **Private**
- [ ] Enseignant invité (rôle **Developer** ou **Maintainer**)
- [ ] Au moins 3 commits dans l'historique (`git log --oneline`)
- [ ] `target/` absent du dépôt (`git status` propre)
- [ ] `IA.md` complété et signé

---

## Synthèse des vérifications

- Dernière commande exécutée : `mvn clean test`
- Résultat : *(OK / ÉCHEC — préciser)*
- Points à revoir avec l'enseignant : *(aucun / lister)*

---

## Questions de validation préparées

*(Préparez une réponse à chacune de ces questions avant la démonstration.)*

1. Quelle est la différence entre la stack et le heap ?
2. Que contient une variable de type objet ?
3. Que se passe-t-il en mémoire quand on écrit `b = a` (où `a` est une `Fraction`) ?
4. À quel moment un objet devient-il éligible au GC ?
5. Pourquoi utilise-t-on `equals()` et non `==` pour comparer des `String` ?
6. Expliquez le PGCD et la normalisation du signe dans `NombreRationnel`.
7. Que fait `super(p, q)` dans le constructeur de `Fraction` ?
8. Démonstration : `new Fraction(2,3).somme(new Fraction(1,6))` → résultat simplifié ?

---

## Signature

**Nom / Prénom :** *(à compléter)*  
**Date :** *(à compléter)*
