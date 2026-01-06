/**
 * Classe principale de l'application Gateway.
 * Point d'entrée de la passerelle API pour l'architecture microservices.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Application Spring Boot pour la passerelle API (Gateway).
 * Cette passerelle sert de point d'entrée unique pour tous les microservices
 * et gère le routage des requêtes vers les services appropriés.
 */
@SpringBootApplication
@EnableDiscoveryClient  // Permet la découverte des services via Eureka
public class GatewayApplication {
    
    /**
     * Point d'entrée principal de l'application Gateway.
     * 
     * @param args Arguments de ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }
}
