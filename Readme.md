## Modules

| Module                                   | Responsabilité |
|------------------------------------------| --- |
| `refactoring-application`                | Contrôleur HTTP, réponse et traduction des erreurs |
| `refactoring-domain/refactoring-domain-core`         | Commande, produit, saison et décision d’affectation |
| `refactoring-domain/refactoring-application-service` | Port d’entrée, traitement de la commande, mapper MapStruct et ports de sortie |
| `refactoring-dataaccess`                       | Adaptateurs Spring Data JPA, mapper MapStruct et schéma SQL |
| `refactoring-container`                        | Démarrage Spring Boot, horloge, notifications et tests d’intégration |


## Running the Application

The main Spring Boot entry point is located in the `com.refactoring.container` package.

* **Class:** `com.refactoring.container.RefactoringServiceApplication`
* **Run via IDE:** Locate `RefactoringServiceApplication.java` and run its `main` method.

## Integration Testing

Integration tests are located in the `com.refactoring.test` package and run against an in-memory **H2 database** so no external database setup is required.
* **Run via IDE:** Right-click `OrderProcessingIntegrationTest` and select **Run**.


