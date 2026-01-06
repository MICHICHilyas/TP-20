/**
 * Modèle représentant un client dans le service voiture.
 * Cette classe est utilisée pour désérialiser les données client
 * reçues du service client via RestTemplate.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.carservice.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Classe modèle pour les informations client.
 * Utilisée pour mapper les données reçues du microservice client.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Client {
    
    /** Identifiant unique du client */
    private Long id;
    
    /** Nom complet du client */
    private String nom;
    
    /** Âge du client */
    private Float age;
}