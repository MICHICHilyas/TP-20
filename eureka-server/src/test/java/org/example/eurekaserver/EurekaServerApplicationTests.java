/**
 * Classe de tests pour le serveur Eureka.
 * Contient les tests d'intégration pour vérifier le bon fonctionnement du serveur de découverte.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.eurekaserver;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Tests d'intégration pour EurekaServerApplication.
 * Vérifie que le contexte Spring du serveur Eureka se charge correctement.
 */
@SpringBootTest
class EurekaServerApplicationTests {

    /**
     * Test de chargement du contexte Spring.
     * Vérifie que le serveur Eureka démarre sans erreur.
     */
    @Test
    void contextLoads() {
        // Le test réussit si le contexte Spring se charge sans erreur
    }
}
