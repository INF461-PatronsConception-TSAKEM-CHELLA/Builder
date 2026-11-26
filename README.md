# Patron de Conception : Builder / Monteur (INF461 / INF4067)

Implémentation en Java du design pattern **Builder** (Université de Yaoundé I — Pr. Kimbi Xaveria).

## 🎯 Objectif
Séparer la construction d'un objet complexe (`Pizza`) de sa représentation, afin qu'un même processus de fabrication (`Directeur` + `MonteurPizza`) puisse produire différentes variantes.

## 📁 Structure du Projet

```text
src/
├── cours/                          # Exemple du cours (2 types de pizza)
│   ├── Pizza.java
│   ├── MonteurPizza.java
│   ├── MonteurPizzaReine.java
│   ├── MonteurPizzaPiquante.java
│   └── Directeur.java
│
├── modifie/                        # Exemple modifié (Ajout d'un 3e monteur : Pizza Végétarienne)
│   ├── Pizza.java
│   ├── MonteurPizza.java
│   ├── MonteurPizzaReine.java
│   ├── MonteurPizzaPiquante.java
│   ├── MonteurPizzaVegetarienne.java
│   └── Directeur.java
│
└── App.java                        # Point d'entrée principal exécutant les deux versions