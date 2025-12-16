# Database per Service - Configuration

Chaque microservice utilise sa propre base de données PostgreSQL pour maintenir l'indépendance et l'isolation des données.

## Bases de données

### 1. portfolio_auth_db
**Service:** auth-service (Port 8090)
**Tables:**
- `admins` - Utilisateurs administrateurs

### 2. portfolio_portfolio_db
**Service:** portfolio-service (Port 8082)
**Tables:**
- `categories` - Catégories de projets
- `projects` - Projets avec relation vers categories
- `certificates` - Certificats

### 3. portfolio_leads_db
**Service:** leads-service (Port 8083)
**Tables:**
- `leads` - Soumissions du formulaire de contact

### 4. admin-service
**Service:** admin-service (Port 8084)
**Base de données:** Aucune (utilise Feign pour appeler les autres services)

## Script de création des bases de données

### Avec Docker (Recommandé)

Les bases de données sont créées automatiquement lors du premier démarrage de PostgreSQL via `docker-compose.yml`.

Le script `init-databases.sh` est exécuté automatiquement dans le conteneur PostgreSQL.

### Sans Docker (PostgreSQL local)

Exécutez les commandes SQL suivantes manuellement dans psql :

```sql
CREATE DATABASE portfolio_auth_db;
CREATE DATABASE portfolio_portfolio_db;
CREATE DATABASE portfolio_leads_db;

GRANT ALL PRIVILEGES ON DATABASE portfolio_auth_db TO portfolio_user;
GRANT ALL PRIVILEGES ON DATABASE portfolio_portfolio_db TO portfolio_user;
GRANT ALL PRIVILEGES ON DATABASE portfolio_leads_db TO portfolio_user;
```

## Avantages

✅ **Indépendance** : Chaque service gère ses propres données
✅ **Isolation** : Un service ne peut pas accéder directement aux données d'un autre
✅ **Scalabilité** : Mise à l'échelle indépendante de chaque base de données
✅ **Évolution** : Schémas de base de données indépendants
✅ **Conforme aux principes microservices**

## Configuration

Chaque service configure sa propre base de données dans `application.properties` ou `application.yml` :

```properties
# Exemple pour auth-service
spring.datasource.url=jdbc:postgresql://localhost:5432/portfolio_auth_db
```

