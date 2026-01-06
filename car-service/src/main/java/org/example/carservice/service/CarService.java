/**
 * Service métier pour la gestion des voitures.
 * Cette classe contient la logique métier pour les opérations sur les voitures
 * et la communication avec le service client via RestTemplate.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.carservice.service;

import lombok.RequiredArgsConstructor;
import org.example.carservice.models.Car;
import org.example.carservice.models.CarResponse;
import org.example.carservice.models.Client;
import org.example.carservice.repositories.CarRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/**
 * Service pour la gestion des voitures.
 * Gère les opérations CRUD et la récupération des informations client
 * associées via le microservice client.
 */
@Service
@RequiredArgsConstructor
public class CarService {
    
    /** Repository pour l'accès aux données des voitures */
    private final CarRepository repositoireVoiture;
    
    /** Client REST pour la communication avec le service client */
    private final RestTemplate clientRest;

    /** URL de base du service client via la gateway */
    private static final String URL_SERVICE_CLIENT = "http://localhost:8888/SERVICE-CLIENT/api/clients/";

    /**
     * Récupère toutes les voitures avec les informations client associées.
     * 
     * @return Liste de toutes les voitures enrichies des données client
     */
    public List<CarResponse> findAll() {
        return repositoireVoiture.findAll().stream()
                .map(this::convertirEnReponse)
                .toList();
    }

    /**
     * Récupère une voiture par son identifiant.
     * 
     * @param identifiant L'identifiant de la voiture recherchée
     * @return La voiture avec les informations client associées
     * @throws Exception Si la voiture n'existe pas
     */
    public CarResponse findById(Long identifiant) throws Exception {
        Car voiture = repositoireVoiture.findById(identifiant).orElseThrow();
        return convertirEnReponse(voiture);
    }

    /**
     * Enregistre une nouvelle voiture dans la base de données.
     * 
     * @param voiture La voiture à enregistrer
     * @return La voiture enregistrée avec son identifiant généré
     */
    public Car save(Car voiture) { 
        return repositoireVoiture.save(voiture); 
    }

    /**
     * Convertit une entité voiture en objet de réponse avec les données client.
     * Appelle le service client via RestTemplate pour récupérer les informations.
     * 
     * @param voiture L'entité voiture à convertir
     * @return L'objet de réponse contenant les données voiture et client
     */
    private CarResponse convertirEnReponse(Car voiture) {
        Client clientInfo = null;
        try {
            // Appel au service client via RestTemplate pour récupérer les informations
            clientInfo = clientRest.getForObject(URL_SERVICE_CLIENT + voiture.getClient_id(), Client.class);
        } catch (Exception exception) {  
            // En cas d'erreur, le client reste null
            clientInfo = null; 
        }

        // Construction de la réponse avec le pattern Builder
        return CarResponse.builder()
                .id(voiture.getId())
                .brand(voiture.getBrand())
                .model(voiture.getModel())
                .matricule(voiture.getMatricule())
                .client(clientInfo)
                .build();
    }
}
