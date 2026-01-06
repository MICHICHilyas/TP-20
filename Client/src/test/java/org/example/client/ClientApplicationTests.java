/**
 * Classe de tests pour l'application Client.
 * Contient les tests d'intégration pour vérifier le bon fonctionnement du microservice.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.client;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Tests d'intégration pour ClientApplication.
 * Vérifie que le contexte Spring se charge correctement.
 */
@SpringBootTest
class ClientApplicationTests {

    /**
     * Test de chargement du contexte Spring.
     * Vérifie que l'application démarre sans erreur.
     */
    @Test
    void contextLoads() {
        // Le test réussit si le contexte Spring se charge sans erreur
    }
}
