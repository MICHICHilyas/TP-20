/**
 * Repository pour l'accès aux données des voitures.
 * Interface étendant JpaRepository pour les opérations CRUD sur les voitures.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.carservice.repositories;

import org.example.carservice.models.Car;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interface Repository pour la gestion des voitures en base de données.
 * Hérite des méthodes CRUD standard de JpaRepository.
 */
public interface CarRepository extends JpaRepository<Car, Long> {
    // Les méthodes CRUD sont héritées automatiquement de JpaRepository
}
