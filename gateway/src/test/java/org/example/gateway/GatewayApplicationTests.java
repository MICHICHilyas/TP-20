/**
 * Classe de tests pour l'application Gateway.
 * Contient les tests d'intégration pour vérifier le bon fonctionnement de la passerelle.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.gateway;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Tests d'intégration pour GatewayApplication.
 * Vérifie que le contexte Spring de la passerelle se charge correctement.
 */
@SpringBootTest
class GatewayApplicationTests {

    /**
     * Test de chargement du contexte Spring.
     * Vérifie que la passerelle démarre sans erreur.
     */
    @Test
    void contextLoads() {
        // Le test réussit si le contexte Spring se charge sans erreur
    }
}
