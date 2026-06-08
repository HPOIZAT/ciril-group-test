# Test Ciril Group - Simulateur de feu de forêt

Simulation de propagation d'incendie de forêt sur une grille réalisé dans le cadre du test technique pour Ciril Group par Hugo POIZAT.

## Prérequis

- Java 21 (JDK)
- Maven 3.9+

## Installation

Cloner le dépôt puis se placer à la racine du projet :

```bash
git clone git@github.com:HPOIZAT/ciril-group-test.git
cd ciril-group-test
```

Compiler le projet et télécharger les dépendances :

```bash
mvn compile
```

## Configuration

Les paramètres de simulation se trouvent dans [src/main/resources/simulationConfig.json](src/main/resources/simulationConfig.json) :

```json
{
  "width": 15,
  "height": 10,
  "propagationProbability": 0.5,
  "initialFires": [[4, 1], [10, 3], [1, 1], [12, 9]]
}
```

- `width` / `height` : dimensions de la grille
- `propagationProbability` : probabilité (entre 0 et 1) qu'un arbre prenne feu à chaque étape s'il est adjacent à un arbre en feu
- `initialFires` : liste des arbres initialement en feu

## Lancement

Exécuter la simulation avec le plugin `exec-maven-plugin` :

```bash
mvn exec:java
```

Ou via le JAR exécutable (fat JAR) :

```bash
mvn package
java -jar target/ciril-group-forest-fire-1.0-SNAPSHOT.jar
```

## Lancement des tests

```bash
mvn test
```
