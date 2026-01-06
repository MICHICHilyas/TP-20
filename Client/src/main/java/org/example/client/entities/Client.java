/**
 * Entité représentant un client dans le système.
 * Cette classe est mappée à une table dans la base de données.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.client.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité JPA représentant un client.
 * Contient les informations de base d'un client.
 */
@Entity  // Marque cette classe comme une entité JPA
@Data    // Génère automatiquement getters, setters, toString, equals, hashCode
@NoArgsConstructor  // Génère un constructeur sans arguments
@AllArgsConstructor // Génère un constructeur avec tous les arguments
public class Client {

    /** Identifiant unique du client, généré automatiquement */
    @Id  // Marque ce champ comme clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-incrémentation
    private Long id;

    /** Nom complet du client */
    private String nom;
    
    /** Âge du client */
    private Float age;

    // Lombok génère automatiquement les getters, setters, constructeurs, etc.
}