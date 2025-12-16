# ⚠️ Erreurs de Tests - Solutions

## Erreur: "Connection failed"

### Description
```
Connection failed. If the problem persists, please check your internet connection or VPN
```

### Cause
Les tests d'intégration (`@SpringBootTest`) essaient de se connecter à :
- **PostgreSQL** (base de données réelle)
- **Redis** (cache)
- **RabbitMQ** (message queue)
- **Eureka** (service discovery)

Si ces services ne sont pas disponibles, les tests échouent.

### Solution ✅

#### 1. Utiliser le profil de test
Tous les tests d'intégration doivent utiliser `@ActiveProfiles("test")` :

```java
@SpringBootTest
@ActiveProfiles("test")  // ← IMPORTANT
@AutoConfigureMockMvc
class AuthControllerIntegrationTest {
    // ...
}
```

#### 2. Configuration H2 (base de données en mémoire)
Le fichier `application-test.properties` configure H2 au lieu de PostgreSQL :

```properties
# H2 In-Memory Database (pas besoin de PostgreSQL)
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driver-class-name=org.h2.Driver
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
```

#### 3. Redis optionnel
Redis est optionnel dans les tests. Si Redis n'est pas disponible, les tests continuent avec un warning.

#### 4. Eureka désactivé
```properties
eureka.client.enabled=false
```

---

## Autres Erreurs Courantes

### Erreur: "Failed to configure DataSource"
**Cause**: Spring Boot essaie de configurer PostgreSQL mais ne trouve pas la configuration.

**Solution**: 
- Vérifier que `application-test.properties` existe
- Vérifier que `@ActiveProfiles("test")` est présent
- Vérifier que H2 est dans les dépendances de test

### Erreur: "Port already in use"
**Cause**: Un service tourne déjà sur le port.

**Solution**:
```powershell
# Trouver le processus
netstat -ano | findstr :8084

# Tuer le processus
taskkill /F /PID <PID>
```

### Erreur: "Redis connection failed"
**Cause**: Les tests essaient de se connecter à Redis.

**Solution**: Redis est optionnel. Le service logue un warning mais continue.

---

## ✅ Checklist pour Résoudre les Erreurs

- [x] `application-test.properties` existe dans `src/test/resources/`
- [x] H2 est dans les dépendances de test (`pom.xml`)
- [x] `@ActiveProfiles("test")` est présent dans les tests d'intégration
- [x] Eureka est désactivé dans le profil test
- [x] Redis est optionnel (pas bloquant)
- [x] Aucun service ne tourne sur les ports de test
- [x] GlobalExceptionHandler gère les erreurs de validation (400) et auth (401)
- [x] AuthController vérifie la présence du token avant logout
- [x] Tests unitaires utilisent des mocks appropriés (pas de stubs inutiles)

---

## 📝 Fichiers de Configuration Test

Tous les services ont maintenant `application-test.properties` :
- ✅ `backend/auth-service/src/test/resources/application-test.properties`
- ✅ `backend/portfolio-service/src/test/resources/application-test.properties`
- ✅ `backend/leads-service/src/test/resources/application-test.properties`
- ✅ `backend/admin-service/src/test/resources/application-test.properties`

---

## 🚀 Exécuter les Tests Sans Erreurs

```bash
# Tests unitaires (pas de connexion nécessaire)
cd backend/auth-service
mvn test -Dtest=*Test

# Tests d'intégration (utilise H2, pas PostgreSQL)
mvn test -Dtest=*IntegrationTest

# Tous les tests
mvn test
```

Les tests devraient maintenant passer sans erreur de connexion ! ✅

---

## ✅ Corrections Appliquées (16/12/2025)

### 1. GlobalExceptionHandler
- ✅ Ajout `@ExceptionHandler(MethodArgumentNotValidException.class)` pour retourner 400
- ✅ Ajout `@ExceptionHandler(ConstraintViolationException.class)` pour validation
- ✅ Ajout gestion "Invalid refresh token" et autres erreurs auth → 401

### 2. AuthController
- ✅ `logout()`: Retourne 401 si token manquant (au lieu de 200)
- ✅ `getCurrentUser()`: Vérifie authentication avant d'accéder à `.getName()`

### 3. TokenBlacklistServiceTest
- ✅ Suppression `setUp()` qui créait des stubs inutiles
- ✅ Correction `testBlacklistTokenExpired`: Ne vérifie plus `opsForValue()` si token expiré
- ✅ Chaque test mocke `opsForValue()` individuellement si nécessaire

### Résultat Final
```
Tests run: 41, Failures: 0, Errors: 0, Skipped: 0 ✅
```

