/**
 * Classe principale de l'application Car Service.
 * Point d'entrée du microservice de gestion des voitures.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.carservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * Application Spring Boot pour le service de gestion des voitures.
 * Cette classe configure le microservice et l'enregistre auprès d'Eureka.
 */
@SpringBootApplication
@EnableDiscoveryClient
public class CarServiceApplication {

    /**
     * Point d'entrée principal de l'application.
     * 
     * @param args Arguments de ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(CarServiceApplication.class, args);
    }
    
    /**
     * Configuration du bean RestTemplate pour les appels HTTP inter-services.
     * Configure les délais de connexion et de lecture à 5 secondes.
     * 
     * @return Instance configurée de RestTemplate
     */
    @Bean
    public RestTemplate restTemplate() {
        // Création d'une nouvelle instance de RestTemplate
        RestTemplate templateRest = new RestTemplate();
        
        // Configuration du délai de connexion (5 secondes)
        ((SimpleClientHttpRequestFactory) templateRest.getRequestFactory())
                .setConnectTimeout(5000);
        
        // Configuration du délai de lecture (5 secondes)
        ((SimpleClientHttpRequestFactory) templateRest.getRequestFactory())
                .setReadTimeout(5000);
        
        return templateRest;
    }
}
