# Indicateurs & Actifs API

API REST développée en Java / Spring Boot, pour s'entraîner à la gestion d'entités liées et au pattern CRUD complet. Le thème (suivi d'indicateurs de mesure liés à des actifs) s'inspire du secteur de l'énergie.

## Stack technique
- Java 17
- Spring Boot (Spring Web, Spring Data JPA)
- Base de données H2 (en mémoire)
- Gradle

## Fonctionnalités
- CRUD complet sur deux entités liées : `Actif` et `Indicateur`
- Relation `@ManyToOne` entre les deux (un Actif peut avoir plusieurs Indicateurs)

## Endpoints

| Méthode | URL | Description |
|---|---|---|
| GET | `/api/actifs` | Liste tous les actifs |
| POST | `/api/actifs` | Crée un actif |
| PUT | `/api/actifs/{id}` | Modifie un actif |
| DELETE | `/api/actifs/{id}` | Supprime un actif |
| GET | `/api/indicateurs` | Liste tous les indicateurs |
| POST | `/api/indicateurs` | Crée un indicateur (lié à un actif) |
| PUT | `/api/indicateurs/{id}` | Modifie un indicateur |
| DELETE | `/api/indicateurs/{id}` | Supprime un indicateur |

## Lancer le projet
```bash
./gradlew bootRun
```
L'API démarre sur `http://localhost:8080`.