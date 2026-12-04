# Persistance et validation : Catalogue de produits avec Spring Boot

## Informations étudiant

- Nom de l'étudiant : [À compléter]
- Groupe : [À compléter]

## Description du projet

Cette application permet de gérer un catalogue de produits à travers une API REST. Elle propose les opérations de consultation, de recherche, de création, de modification et de suppression. Les produits sont enregistrés dans une base de données H2 en mémoire.

## Technologies

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Jakarta Bean Validation
- Maven

## Lancement de l'application

```bash
./mvnw spring-boot:run
```

Sous Windows, le wrapper peut être lancé avec `.\mvnw.cmd spring-boot:run`.

## Configuration de la base de données

H2 est une base de données en mémoire nommée `produitsdb` (`jdbc:h2:mem:produitsdb`). La base est recréée à chaque redémarrage de l'application. Hibernate crée et met à jour automatiquement le schéma de la table. La console H2 est accessible à l'adresse `http://localhost:8080/h2-console`, avec l'URL JDBC `jdbc:h2:mem:produitsdb`, l'utilisateur `sa` et un mot de passe vide.

## Documentation de l'API REST

| Méthode | Endpoint | Description | Codes de statut |
|---|---|---|---|
| GET | `/api/produits` | Lister tous les produits | 200 |
| GET | `/api/produits?nom=Sty` | Rechercher des produits par nom | 200 |
| GET | `/api/produits/{id}` | Récupérer un produit | 200, 404 |
| POST | `/api/produits` | Créer un produit | 201, 400 |
| PUT | `/api/produits/{id}` | Modifier un produit | 200, 400, 404 |
| DELETE | `/api/produits/{id}` | Supprimer un produit | 204, 404 |

## Règles de validation

| Champ | Règle | Message d'erreur |
|---|---|---|
| nom | Ne doit pas être vide ou blanc | Le nom est obligatoire |
| prix | Doit être strictement positif | Le prix doit etre positif |
| stock | Doit être positif ou égal à zéro | Le stock ne peut pas etre negatif |

L'annotation `@Valid` déclenche la validation du corps JSON reçu lors des requêtes de création et de modification.

## Pourquoi ne pas implémenter les méthodes du dépôt ?

- `JpaRepository` fournit déjà les opérations CRUD les plus courantes.
- Spring Data JPA génère automatiquement l'implémentation du dépôt.
- Il interprète les noms de méthodes comme `findByNomContaining` pour construire les requêtes.
- Cette génération évite d'écrire beaucoup de code répétitif.
- Elle rend les opérations sur la base de données plus faciles à maintenir.

## Conclusion

Ce projet montre comment persister des données avec JPA et Spring Data JPA, valider les entrées avec Jakarta Bean Validation et exposer ces fonctionnalités dans une API REST Spring Boot.
