# Gestion État Civil – Mairie (Java)

##  Présentation du projet

Ce projet a été réalisé dans le cadre d’un **projet universitaire en Licence 2 Informatique(Année universitaire 2024-2025)**, dans le module de **Programmation Orientée Objet (POO)**.

Il s’agit d’une application Java permettant de **gérer l’état civil d’une mairie**, en prenant en compte les liens logiques entre les citoyens, les mariages, les divorces et les naissances.

Le projet met en œuvre le **pattern MVC (Modèle – Vue – Contrôleur)** ainsi qu’une **interface graphique Swing**.

---

##  Objectifs pédagogiques

- Mettre en pratique les concepts fondamentaux de la **POO** :
  - classes et objets
  - héritage
  - classes abstraites
  - polymorphisme
- Appliquer une **architecture MVC**
- Concevoir une **interface graphique en Java Swing**
- Gérer des **entités fortement liées** (citoyens, mariages, divorces, naissances)
- Travailler sur la **cohérence des données**

---

##  Fonctionnalités principales

L’application permet de :

-  Enregistrer un **nouveau citoyen**
-  Déclarer un **mariage**
-  Déclarer un **divorce**
-  Enregistrer une **naissance**
-  Consulter l’**état civil d’un citoyen**
-  Afficher la **liste des citoyens enregistrés**

Toutes ces fonctionnalités sont interconnectées, ce qui constitue la principale difficulté du projet.

---

##  Architecture du projet (MVC)

Le projet est structuré en trois packages principaux :

- **Model**
  - Contient les classes métier (Citoyen, Mariage, Divorce, Naissance, Mairie, etc.)
  - Gère les données et la logique métier

- **Vue**
  - Contient les interfaces graphiques
  - Implémentée avec **Swing** (`JFrame`, `JLabel`, `JButton`, `JTextField`, etc.)

- **Controleur**
  - Fait le lien entre les vues et le modèle
  - Utilise des `ActionListener` pour gérer les interactions utilisateur

---

##  Interface graphique

L’interface graphique a été développée avec **Java Swing** afin de permettre aux employés de la mairie de :

- saisir des informations facilement,
- naviguer entre les différentes fonctionnalités,
- consulter l’état civil des citoyens.

---

##  Difficultés rencontrées

Les principales difficultés du projet concernaient :

- la gestion des **relations entre les entités** (mariage, divorce, enfants, citoyens),
- la cohérence des données lors des mises à jour,
- certaines méthodes complexes comme la consultation de l’**état civil d’un citoyen**,
- la gestion des contrôleurs reliant les vues au modèle.

---

##  Technologies utilisées

- **Java**
- **Java Swing**
- **Programmation Orientée Objet**
- **Pattern MVC**

