/**
 * Classe principale de l'application Client.
 * Point d'entrée du microservice de gestion des clients.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Application Spring Boot pour le service de gestion des clients.
 * Cette classe configure le microservice et l'enregistre auprès d'Eureka.
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ClientApplication {

    /**
     * Point d'entrée principal de l'application.
     * 
     * @param args Arguments de ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(ClientApplication.class, args);
    }
}
