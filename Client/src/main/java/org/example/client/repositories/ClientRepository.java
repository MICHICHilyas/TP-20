/**
 * Repository pour l'accès aux données des clients.
 * Interface étendant JpaRepository pour les opérations CRUD sur les clients.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.client.repositories;

import org.example.client.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Interface Repository pour la gestion des clients en base de données.
 * Hérite des méthodes CRUD standard de JpaRepository.
 */
@Repository  // Marque cette interface comme un composant Repository Spring
public interface ClientRepository extends JpaRepository<Client, Long> {
    // Les méthodes CRUD sont héritées automatiquement de JpaRepository
}
