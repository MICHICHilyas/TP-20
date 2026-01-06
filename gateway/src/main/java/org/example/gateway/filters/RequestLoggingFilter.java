/**
 * Filtre de journalisation des requêtes HTTP.
 * Intercepte toutes les requêtes entrantes et sortantes pour les journaliser.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 */
package org.example.gateway.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * Filtre de journalisation pour les requêtes et réponses HTTP.
 * Ce filtre enregistre les informations des requêtes entrantes et
 * les codes de statut des réponses sortantes.
 */
@Component
public class RequestLoggingFilter implements Filter {

    /** Logger pour enregistrer les informations des requêtes */
    private static final Logger journaliseur = LoggerFactory.getLogger(RequestLoggingFilter.class);

    /**
     * Méthode de filtrage exécutée pour chaque requête HTTP.
     * Journalise les informations de la requête entrante et le statut de la réponse.
     * 
     * @param requete L'objet ServletRequest contenant la requête du client
     * @param reponse L'objet ServletResponse contenant la réponse du serveur
     * @param chaineDeFiltre La chaîne de filtres à exécuter
     * @throws IOException En cas d'erreur d'entrée/sortie
     * @throws ServletException En cas d'erreur de servlet
     */
    @Override
    public void doFilter(ServletRequest requete, ServletResponse reponse, FilterChain chaineDeFiltre) 
            throws IOException, ServletException {
        
        // Conversion en types HTTP spécifiques
        HttpServletRequest requeteHttp = (HttpServletRequest) requete;
        HttpServletResponse reponseHttp = (HttpServletResponse) reponse;
        
        // Journalisation de la requête entrante
        journaliseur.info("Requête entrante: {} {}", requeteHttp.getMethod(), requeteHttp.getRequestURI());
        
        // Passage au filtre suivant dans la chaîne
        chaineDeFiltre.doFilter(requete, reponse);
        
        // Journalisation du statut de la réponse sortante
        journaliseur.info("Statut de la réponse sortante: {}", reponseHttp.getStatus());
    }
}
