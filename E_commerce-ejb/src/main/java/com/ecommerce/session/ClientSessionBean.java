package com.ecommerce.session;

import com.ecommerce.entities.Client;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.NoResultException;
import java.util.List;

@Stateless
public class ClientSessionBean {
    
    @PersistenceContext(unitName = "E_commerce-ejbPU")
    private EntityManager em;
    
    // Créer un nouveau client (inscription)
    public void creerClient(Client client) {
        em.persist(client);
    }
    
    // Authentifier un client
    public Client authentifier(String email, String motDePasse) {
        try {
            return em.createNamedQuery("Client.findByEmail", Client.class)
                    .setParameter("email", email)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
    
    // Trouver un client par ID
    public Client trouverClient(String id) {
        return em.find(Client.class, id);
    }
    
    // Lister tous les clients
    public List<Client> listerClients() {
        return em.createNamedQuery("Client.findAll", Client.class)
                .getResultList();
    }
    
    // Mettre à jour un client
    public void modifierClient(Client client) {
        em.merge(client);
    }
    
    // Supprimer un client
    public void supprimerClient(String id) {
        Client client = trouverClient(id);
        if (client != null) {
            em.remove(client);
        }
    }
}