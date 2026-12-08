# Distributed Commerce 
Application web distribuée de gestion des clients, des catégories, des produits et des commandes. Le projet met en pratique une architecture microservices pilotée par les événements, avec CQRS, Event Sourcing et un traitement analytique des commandes activées.


## Fonctionnalités

- Création, modification et consultation des clients, catégories et produits.
- Gestion des commandes, des lignes, des remises et des transitions de statut.
- Vérification des références client et produit via OpenFeign.
- Publication des activations dans Kafka et calcul du nombre et du montant des commandes sur des fenêtres de 5 secondes.
- Interface Angular connectée aux API via la Gateway.

## Technologies

Java 21, Maven, Spring Boot 3.5.0, Spring Cloud 2025.0.0, Axon Framework 4.12.0, Spring Data JPA, MySQL, Kafka, Spring Cloud Stream, Kafka Streams, Angular 21, Swagger et Docker Compose.

## Architecture

![Événement Kafka reçu](screenshots/classe1.png)

Axon Server conserve les événements métier. MySQL stocke les projections de lecture de chaque domaine. Les lectures passent par QueryGateway et les écritures par CommandGateway. Kafka transporte les événements d'intégration destinés au service Analytics.

## Structure du projet

```text
├── customer-service/     # Clients
├── inventory-service/    # Catégories et produits
├── order-service/        # Commandes et lignes
├── analytics-service/    # Statistiques Kafka Streams
├── discovery-service/    # Eureka
├── gateway-service/      # Routage HTTP
├── config-service/       # Configuration centralisée
├── config-repo/          # Configuration Git
├── frontend-angular/    # Interface web
├── infra/                # Initialisation MySQL
├── screenshots/          # Captures de validation
├── docker-compose.yml
└── pom.xml
```

## Démarrage local

Prérequis : JDK 21, Maven, Git, Docker Desktop, IntelliJ IDEA et Node.js 22.12+.

À la racine du projet, créer un fichier `.env` s'il n'existe pas encore (PowerShell) :

```powershell
if (-not (Test-Path .env)) {
    @(
        "MYSQL_ROOT_PASSWORD=$([guid]::NewGuid().ToString('N'))"
        "DB_PASSWORD=$([guid]::NewGuid().ToString('N'))"
    ) | Set-Content -Encoding ascii .env
}
```

Démarrer les infrastructures, puis compiler le backend :

```powershell
docker compose up -d mysql axonserver kafka kafka-init
mvn clean package -DskipTests
```

Si Kafka échoue avec une erreur `AccessDeniedException` sur son volume, corriger les permissions sans supprimer les données :

```powershell
docker compose run --rm --no-deps --user 0:0 --entrypoint /bin/sh kafka -c "chown -R 1000:1000 /tmp/kraft-combined-logs"
docker compose up -d kafka kafka-init
```

Dans IntelliJ, ouvrir le POM racine avec Java 21. Renseigner `DB_PASSWORD` (valeur du `.env`) dans les configurations Run des trois services métier, et `CONFIG_GIT_URI` (URI absolue du dépôt Git local) pour Config-Service. Le dépôt doit contenir la branche `main` et les fichiers `config-repo` versionnés.

Lancer les classes principales dans cet ordre : Discovery, Config, Customer, Inventory, Order, Analytics et Gateway. Vérifier le démarrage de chaque service.

Démarrer Angular dans un terminal séparé :

```powershell
cd frontend-angular
npm install
npm start
```

Le déploiement complet est également prévu avec `docker compose up -d --build`, à utiliser à la place du lancement IntelliJ (pas simultanément).

## Accès aux services

| Composant | Adresse locale |
|---|---|
| Angular | http://localhost:4200 |
| Gateway | http://localhost:8888 |
| Eureka | http://localhost:8761 |
| Config Server | http://localhost:9999/customer-service/default |
| Customer Swagger | http://localhost:8081/swagger-ui/index.html |
| Inventory Swagger | http://localhost:8082/swagger-ui/index.html |
| Order Swagger | http://localhost:8083/swagger-ui/index.html |
| Analytics Swagger | http://localhost:8084/swagger-ui/index.html |
| Axon Server | http://localhost:8024 |
| Kafka / MySQL | localhost:9092 / localhost:3306 |

## Captures d'écran

### Interface Angular

**Gestion des clients**

![Gestion des clients](screenshots/14-angular-clients.png)

**Catalogue des produits**

![Catalogue des produits](screenshots/15-angular-produits.png)

[Gestion des catégories](screenshots/16-angular-categories.png)

**Gestion des commandes**

![Gestion des commandes](screenshots/17-angular-commandes.png)

[Modification des statuts](screenshots/18-angular-statuts.png)

### Infrastructure

**Eureka — Enregistrement des microservices**

![Eureka](screenshots/09-eureka.png)

**Axon Server — Connexions des services métier**

![Axon Server](screenshots/11-axon-server.png)

[Configuration centralisée](screenshots/10-config-server.png)

### Tests des API et persistance

| Service | Captures Swagger et SQL |
|---|---|
| Customer | [Création](screenshots/01-client-creation.png) · [Consultation par ID](screenshots/02-client-detail.png) |
| Inventory | [Création catégorie](screenshots/03-categorie-creation.png) · [Création produit](screenshots/04-produit-creation.png) · [Liste des produits](screenshots/05-produits-liste.png) |
| Order | [Création](screenshots/06-commande-creation.png) · [Modification des lignes](screenshots/07-commande-lignes.png) · [Activation](screenshots/13-commande-activation.png) |
| MySQL | [Projection des commandes et lignes](screenshots/08-mysql-commandes.png) |

### Kafka et Analytics

L'activation d'une commande publie un événement sur `orders-activated`. Le service Analytics agrège ces événements par fenêtres de 5 secondes et publie ses résultats sur `order-statistics`.

```powershell
docker compose exec kafka /opt/kafka/bin/kafka-console-consumer.sh --bootstrap-server kafka:29092 --topic orders-activated --from-beginning
```

![Événement Kafka reçu](screenshots/12-kafka-message.png)

Les statistiques sont accessibles via `http://localhost:8084/stats?seconds=300`.

## Validation et limites

Les captures montrent les opérations métier, les projections SQL, les services techniques et la réception d'un événement Kafka. Le résultat agrégé Analytics et le déploiement intégral Docker restent à confirmer par des tests dédiés. Les corrections de compatibilité Guava/gRPC, du chemin Git de Config Server et des requêtes Axon locales doivent être conservées dans le code. Le stock est contrôlé mais n'est pas automatiquement réservé ni décrémenté. L'application est destinée à une démonstration locale, sans authentification de production.

Certaines coordonnées personnelles ont été masquées dans les captures destinées à la publication.
