# 📦 IA Prediction - Machine Learning en Java

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)
![Tribuo](https://img.shields.io/badge/Tribuo-ML-blue?style=for-the-badge)

Un projet éducatif (Travaux Pratiques) visant à découvrir et mettre en pratique l'**Intelligence Artificielle** (Machine Learning classique) directement dans l'écosystème **Java**, appliqué au secteur de la **logistique**.

## 🎯 Objectifs du projet

L'objectif de ce projet est de démystifier l'apprentissage automatique et de prouver qu'il est possible de créer des pipelines ML performants en Java sans avoir besoin de changer de langage. 

Il permet de :
1. Comprendre le fonctionnement d'un algorithme d'apprentissage sous le capot (Descente de gradient codée de zéro).
2. Créer un pipeline professionnel de Machine Learning avec le framework **Tribuo** (développé par Oracle Labs).
3. Résoudre des problèmes logistiques concrets :
   - Prédire si une livraison sera en retard.
   - Prédire les conditions météorologiques à partir des retards constatés.

## 🚀 Fonctionnalités & Structure

### 🧠 1. De la théorie à la pratique (From Scratch)
* **`LinearRegressionSupervised.java`** : Une implémentation d'une régression linéaire développée "from scratch" sans aucune bibliothèque externe. Idéal pour comprendre comment la machine s'ajuste mathématiquement en calculant ses erreurs pas à pas.

### 🚛 2. TP 1 : Prédiction des retards (Régression Logistique)
* **`LogistiqueLMIATests.java`** : Implémentation complète d'un pipeline ML avec Tribuo. L'algorithme CART de classification s'entraîne sur un fichier CSV de livraisons simulées (`livraison_retards_dataset.csv`) pour comprendre les relations entre les données d'entrée (heure, distance, pluie, type de véhicule) et prédire un retard.
* **Prétraitement** : Nettoyage et encodage automatique des données via Tribuo et le `HeureDepartPreprocessor`.
* **Évaluation** : Génération d'un rapport de performance pour jauger la pertinence de l'IA (Accuracy, Matrice de confusion, F1-Score).

### 🌧️ 3. TP 2 : Prédiction météo (Arbre de Décision)
* **`TpPluiePredictionTests.java`** : Le "Pour aller plus loin". Ce module inverse le processus classique vu dans le TP1. Il utilise un Arbre de Décision (CARTClassificationTrainer) de Tribuo pour prédire les probabilités de pluie d'un jour précis en fonction de la présence de retards sur la route.

## 🛠️ Technologies Utilisées

* **Java 17+**
* **Maven** : Gestion de projet et de dépendances.
* **Tribuo (4.3.2)** : Le framework de ML principal pour le requêtage, l'entraînement et l'évaluation des algorithmes (Oracle).
* **JUnit 5 & Mockito** : Pour structurer l'exécution des entraînements et des évaluations via des tests unitaires de validation.

## ⚙️ Installation et Exécution

### Prérequis
- Avoir **Java 17** ou supérieur d'installé.
- Avoir **Maven** installé et configuré (ou exécuter le projet depuis un IDE disposant de Maven).

### Lancer le projet

1. **Cloner le repository :**
   ```bash
   git clone https://github.com/An0sun/ia-prediction.git
   cd ia-prediction
   ```

2. **Lancer l'entraînement et les tests :**
   La totalité du processus de Machine Learning a été écrite sous forme de classes de "Tests".
   Pour démarrer le processus (prétraitement, entraînement des modèles, évaluation et prédiction), exécutez la commande :
   ```bash
   mvn clean test
   ```
   
> **Note :** Vous pouvez importer ce projet directement dans votre IDE favori (IntelliJ IDEA, Eclipse, VS Code) puis exécuter les fichiers `LogistiqueLMIATests` et `TpPluiePredictionTests` manuellement via l'interface graphique afin de visualiser la sortie des réseaux au fur et à mesure de l'entraînement.
