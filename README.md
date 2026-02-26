# TP2 - Persistence avec JPA

## Auteur
ANDRIAMANOMEMAMY Todisoa Bien Aimée

## Description
API REST avec persistence JPA complète incluant :
- 5 entités JPA (Product, Category, Supplier, Order, OrderItem)
- Relations complexes (@ManyToOne, @OneToMany)
- Requêtes JPQL optimisées en utilisant Join Fetch
- Transactions géréesavec @Transactional
- Tests complets des apis et logs ans hibernate

## Modèle de Données
### Entités et relations
![alt text](image-1.png)

### Diagramme de classe
![alt text](image.png)


## Lancement
``docker-compose down -v``

``mvn clean package``

``docker-compose up --build``

## Endpoints
### Products (TP1)
GET : Lister tous les produits  : ``http://localhost:8080/products-api-1.0-SNAPSHOT/api/products``

GET : Récupéerer un produit par son id : ``http://localhost:8080/products-api-1.0-SNAPSHOT/api/products/6bed0159-61e4-4c96-932c-cc0c776bd25f``

POST : Création d'un nouveau produit : ``http://localhost:8080/products-api-1.0-SNAPSHOT/api/products``

PUT : Modification d'un produit par son id : ``http://localhost:8080/products-api-1.0-SNAPSHOT/api/products/aaee3fe3-6127-4734-9795-85bdb3c8d5b9``

DELETE : Supprimer un produit par son id : `` http://localhost:8080/products-api-1.0-SNAPSHOT/api/products/aaee3fe3-6127-4734-9795-85bdb3c8d5b9``

## Les endpoints et Tests Effectués
Partie 2 : Création de tables créées et vérification du structure (aussi FK)  : ``http://localhost:8081/products-api-1.0-SNAPSHOT/api/test-entities``

Partie 3 : CRUD complet + count() : ``http://localhost:8081/products-api-1.0-SNAPSHOT/api/test-repositories``

Partie 4: Test du rollback transactionnel : ``http://localhost:8081/products-api-1.0-SNAPSHOT/api/test-transactions/rollback``

Partie 5 : Insèrtion d'une commande et suppression: full-scenario : ``http://localhost:8081/products-api-1.0-SNAPSHOT/api/test-orders/full-scenario``

Partie 6 : Test d'intégration de toutes les requêtes JPQL avancées : ``http://localhost:8081/products-api-1.0-SNAPSHOT/api/stats/categories``

Partie 7 : N+1 - Slow : ``http://localhost:8081/products-api-1.0-SNAPSHOT/api/performance/products/slow``

Partie 7 : Requête optimisé - Fast: ``http://localhost:8081/products-api-1.0-SNAPSHOT/api/performance/products/fast``


## Difficultés Rencontrées
- Gestion des transactions avec JPA et WildFly : Erreur WFLYJPA0060: Transaction is required au début. J'ai du mal à l'intsallation et tout avec Wildfly 

- Problème N+1 sur les relations : Chargement des Category et Supplier pour chaque Product entraînant de multiples requêtes SQL.

- JPQL avec DTO : Difficulté à créer les projections CategoryStats correctement.

## Points Clés Appris
- Requêtes JPQL avancées et DTO : Comment écrire des requêtes d’agrégation, des sous-requêtes, et utiliser des projections DTO pour ne pas exposer directement les entités.

- Optimisation des performances avec JPA : Utilisation de JOIN FETCH, @BatchSize pour éviter le problème N+1 et améliorer le chargement des relations.

- Tests intégrés et logs SQL : Vérification des comportements attendus en base avec Postman et lecture des logs Hibernate pour comprendre les requêtes générées.
