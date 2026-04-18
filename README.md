# Système de Gestion de Compagnie Aérienne

**Module II.102 — Algorithme et Programmation**
**ISEP — Projet Assisté (Séances 1 & 2)**

---

## Prérequis

- Java JDK 25.0.2
- IntelliJ IDEA
- Apache Maven 3.9.x ou supérieur

---

## Lancer le projet

1. Ouvrir IntelliJ IDEA File -> Open -> sélectionner le fichier `pom.xml` -> Open as Project

2. Dans le panneau Maven (à droite), cliquer sur Reload All Maven Projects pour télécharger les dépendances

3. Ouvrir `Main.java` et cliquer sur **Run** pour lancer le programme

---

## Lancer les tests unitaires

Ouvrir `TestsUnitaires.java` dans `src/test/java` et cliquer sur Run.
Les 25 tests doivent s'afficher en vert.

---

## Fonctionnalités

- Gestion des vols, passagers, réservations, équipage et avions
- Import des vols depuis un fichier CSV (`data/vols.csv`)
- Export des réservations vers un fichier CSV (`data/reservations.csv`)
- 25 tests unitaires JUnit 5 couvrant l'ensemble des classes
