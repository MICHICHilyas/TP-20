/**
 * Classe principale du serveur Eureka.
 * Point d'entrée du service de découverte pour l'architecture microservices.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.eurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Application Spring Boot pour le serveur Eureka.
 * Ce serveur permet l'enregistrement et la découverte des microservices.
 * Tous les services de l'architecture s'enregistrent ici pour être découverts.
 */
@SpringBootApplication
@EnableEurekaServer  // Active la fonctionnalité serveur Eureka
public class EurekaServerApplication {

    /**
     * Point d'entrée principal de l'application Eureka Server.
     * 
     * @param args Arguments de ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(EurekaServerApplication.class, args);
    }
}
