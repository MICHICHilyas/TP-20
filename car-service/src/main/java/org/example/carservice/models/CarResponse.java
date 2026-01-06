/**
 * DTO (Data Transfer Object) pour la réponse des voitures.
 * Contient les informations de la voiture avec les détails du client associé.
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
 * Classe de réponse pour l'API des voitures.
 * Utilisée pour retourner les informations complètes d'une voiture
 * incluant les détails du client propriétaire.
 */
@Data 
@Builder 
@NoArgsConstructor 
@AllArgsConstructor
public class CarResponse {
    
    /** Identifiant unique de la voiture */
    private Long id;
    
    /** Marque de la voiture */
    private String brand;
    
    /** Modèle de la voiture */
    private String model;
    
    /** Numéro d'immatriculation */
    private String matricule;
    
    /** Informations complètes du client propriétaire */
    private Client client;
}