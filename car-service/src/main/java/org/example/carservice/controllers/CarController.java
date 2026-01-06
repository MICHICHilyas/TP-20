/**
 * Contrôleur REST pour la gestion des voitures.
 * Ce contrôleur expose les endpoints pour les opérations CRUD sur les voitures.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.carservice.controllers;

import lombok.RequiredArgsConstructor;
import org.example.carservice.models.Car;
import org.example.carservice.models.CarResponse;
import org.example.carservice.service.CarService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour gérer les voitures.
 * Fournit les endpoints pour récupérer, créer et manipuler les voitures.
 */
@RestController
@RequestMapping("/api/car")
@RequiredArgsConstructor
public class CarController {
    
    /** Service de gestion des voitures injecté automatiquement */
    private final CarService serviceVoiture;

    /**
     * Récupère la liste de toutes les voitures.
     * 
     * @return Liste de toutes les voitures avec les informations client associées
     */
    @GetMapping
    public List<CarResponse> recupererToutesLesVoitures() { 
        return serviceVoiture.findAll(); 
    }

    /**
     * Récupère une voiture par son identifiant.
     * 
     * @param identifiant L'identifiant unique de la voiture
     * @return La voiture correspondante avec les informations client
     * @throws Exception Si la voiture n'est pas trouvée
     */
    @GetMapping("/{id}")
    public CarResponse recupererParId(@PathVariable("id") Long identifiant) throws Exception {
        return serviceVoiture.findById(identifiant);
    }

    /**
     * Enregistre une nouvelle voiture.
     * 
     * @param voiture La voiture à enregistrer
     * @return La voiture enregistrée avec son identifiant généré
     */
    @PostMapping
    public Car enregistrerVoiture(@RequestBody Car voiture) { 
        return serviceVoiture.save(voiture); 
    }
}