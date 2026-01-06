/**
 * Classe de tests pour l'application Car Service.
 * Contient les tests d'intégration pour vérifier le bon fonctionnement du microservice.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.carservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Tests d'intégration pour CarServiceApplication.
 * Vérifie que le contexte Spring se charge correctement.
 */
@SpringBootTest
class CarServiceApplicationTests {

    /**
     * Test de chargement du contexte Spring.
     * Vérifie que l'application démarre sans erreur.
     */
    @Test
    void contextLoads() {
        // Le test réussit si le contexte Spring se charge sans erreur
    }
}
