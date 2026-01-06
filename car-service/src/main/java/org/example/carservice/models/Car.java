/**
 * Entité représentant une voiture dans le système.
 * Cette classe est mappée à une table dans la base de données.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.carservice.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité JPA représentant une voiture.
 * Contient les informations de base d'une voiture ainsi que
 * la référence vers le client propriétaire.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Car {
    
    /** Identifiant unique de la voiture, généré automatiquement */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /** Marque de la voiture (ex: Toyota, BMW, etc.) */
    private String brand;
    
    /** Modèle de la voiture (ex: Corolla, Serie 3, etc.) */
    private String model;
    
    /** Numéro d'immatriculation de la voiture */
    private String matricule;
    
    /** Identifiant du client propriétaire de la voiture */
    private Long client_id;
}