/**
 * Service métier pour la gestion des clients.
 * Cette classe contient la logique métier pour les opérations sur les clients.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.client.services;

import org.example.client.entities.Client;
import org.example.client.repositories.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service pour la gestion des clients.
 * Gère les opérations CRUD et la logique métier associée aux clients.
 */
@Service  // Marque cette classe comme un composant Service Spring
public class ClientService {

    /** Repository pour l'accès aux données des clients */
    @Autowired  // Injection de dépendance automatique
    private ClientRepository repositoireClient;

    /**
     * Récupère tous les clients de la base de données.
     * 
     * @return Liste de tous les clients enregistrés
     */
    public List<Client> findAll() {
        return repositoireClient.findAll();
    }

    /**
     * Récupère un client par son identifiant unique.
     * 
     * @param identifiant Identifiant du client recherché
     * @return Le client correspondant à l'identifiant
     * @throws Exception Si aucun client n'est trouvé avec cet identifiant
     */
    public Client findById(Long identifiant) throws Exception {
        return repositoireClient.findById(identifiant)
                .orElseThrow(() -> new Exception("Client non trouvé avec l'ID: " + identifiant));
    }

    /**
     * Ajoute un nouveau client ou met à jour un client existant.
     * 
     * @param nouveauClient Le client à sauvegarder
     * @return Le client sauvegardé avec son identifiant généré
     */
    public Client addClient(Client nouveauClient) {
        return repositoireClient.save(nouveauClient);
    }

    // D'autres méthodes métier peuvent être ajoutées ici selon les besoins
}