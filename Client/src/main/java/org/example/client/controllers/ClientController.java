/**
 * Contrôleur REST pour la gestion des clients.
 * Ce contrôleur expose les endpoints pour les opérations CRUD sur les clients.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.client.controllers;

import org.example.client.entities.Client;
import org.example.client.services.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour gérer les opérations sur les clients.
 * Fournit les endpoints pour récupérer, créer et manipuler les clients.
 */
@RestController
@RequestMapping("/api/clients")  // Préfixe de tous les endpoints de ce contrôleur
public class ClientController {

    /** Service de gestion des clients injecté automatiquement */
    @Autowired
    private ClientService serviceClient;

    /**
     * Récupère la liste complète de tous les clients.
     * 
     * @return Liste de tous les clients enregistrés en base de données
     */
    @GetMapping
    public List<Client> recupererTousLesClients() {
        return serviceClient.findAll();
    }

    /**
     * Récupère un client par son identifiant unique.
     * 
     * @param identifiant L'identifiant du client recherché
     * @return ResponseEntity contenant le client ou un message d'erreur
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> recupererParId(@PathVariable("id") Long identifiant) {
        try {
            Client clientTrouve = serviceClient.findById(identifiant);
            return ResponseEntity.ok(clientTrouve);
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Erreur: " + exception.getMessage());
        }
    }

    /**
     * Enregistre un nouveau client dans le système.
     * 
     * @param nouveauClient Le client à enregistrer
     * @return ResponseEntity contenant le client créé avec le statut HTTP 201
     */
    @PostMapping
    public ResponseEntity<Client> enregistrerClient(@RequestBody Client nouveauClient) {
        Client clientSauvegarde = serviceClient.addClient(nouveauClient);
        return ResponseEntity.status(HttpStatus.CREATED).body(clientSauvegarde);
    }
}
