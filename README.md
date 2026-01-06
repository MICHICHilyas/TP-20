# TP-20 : Architecture Microservices avec RestTemplate

## 📋 Description

Ce projet illustre une architecture microservices utilisant **RestTemplate** pour la communication synchrone entre services. RestTemplate est le client HTTP traditionnel de Spring pour effectuer des appels REST.

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                       Gateway                                │
│                     (Port 8888)                              │
└─────────────────────────┬───────────────────────────────────┘
                          │
┌─────────────────────────┼───────────────────────────────────┐
│                   Eureka Server                              │
│                    (Port 8761)                               │
└─────────────────────────┬───────────────────────────────────┘
                          │
          ┌───────────────┼───────────────┐
          │                               │
┌─────────┴─────────┐         ┌──────────┴────────┐
│  Service Client   │◄────────│  Service Voiture  │
│                   │RestTemplate                  │
└───────────────────┘         └───────────────────┘
```

## 🛠️ Technologies Utilisées

| Technologie | Description |
|-------------|-------------|
| Java 17+ | Langage de programmation |
| Spring Boot 3.x | Framework applicatif |
| Spring Cloud | Suite microservices |
| RestTemplate | Client HTTP synchrone |
| Eureka | Service Discovery |
| Maven | Gestionnaire de build |

## 📁 Structure du Projet

```
TP-20-Ilyas/
├── eureka-server/          # Serveur de découverte
│   ├── src/
│   └── pom.xml
├── gateway/                # API Gateway
│   ├── src/
│   └── pom.xml
├── car-service/            # Service de gestion des voitures
│   ├── src/
│   └── pom.xml
└── Client/                 # Service de gestion des clients
    ├── src/
    └── pom.xml
```

## 🚀 Démarrage

### Ordre de Lancement

```bash
# 1. Eureka Server
cd eureka-server && mvn spring-boot:run

# 2. Gateway
cd gateway && mvn spring-boot:run

# 3. Car Service
cd car-service && mvn spring-boot:run

# 4. Client Service
cd Client && mvn spring-boot:run
```

## 🔧 Configuration RestTemplate

```java
@Configuration
public class RestTemplateConfig {
    
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
```

## 📡 Exemple d'Utilisation

```java
@Service
public class ClientService {
    
    @Autowired
    private RestTemplate restTemplate;
    
    public List<Voiture> getVoituresClient(Long clientId) {
        String url = "http://car-service/voitures/client/" + clientId;
        return restTemplate.getForObject(url, List.class);
    }
}
```

## 🌐 Points d'Accès

| Service | Port | URL |
|---------|------|-----|
| Eureka | 8761 | http://localhost:8761 |
| Gateway | 8888 | http://localhost:8888 |
| Car Service | 8082 | http://localhost:8082 |
| Client Service | 8081 | http://localhost:8081 |

## ✨ Fonctionnalités

- ✅ Communication synchrone avec RestTemplate
- ✅ Load Balancing via @LoadBalanced
- ✅ Service Discovery avec Eureka
- ✅ Routage via Spring Cloud Gateway

## ⚠️ Note sur RestTemplate

RestTemplate est en mode **maintenance** depuis Spring 5. Pour les nouveaux projets, il est recommandé d'utiliser **WebClient** (voir TP-21).

## � Captures d'écran

### Eureka Dashboard
![Eureka](image.png)

### Services enregistrés
![Services](image-1.png)

### Test RestTemplate
![RestTemplate Test](image-2.png)

### Réponse API
![API Response](image-3.png)

### Communication inter-services
![Inter-service](image-4.png)

### Gateway Routing
![Gateway](image-5.png)

### Architecture complète
![Architecture](image-6.png)

## �👨‍💻 Auteur

**Ilyas MICHICH**

---
*Travail Pratique - Communication Microservices avec RestTemplate*
