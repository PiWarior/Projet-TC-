package com.ecommerce.session;

import com.ecommerce.entities.Commande;
import com.ecommerce.entities.LigneCommande;
import com.ecommerce.entities.Client;
import com.ecommerce.entities.Produit;
import jakarta.ejb.Stateless;
import jakarta.ejb.EJB;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.UUID;

@Stateless
public class CommandeSessionBean {
    
    @PersistenceContext(unitName = "E_commerce-ejbPU")
    private EntityManager em;
    
    @EJB
    private ProduitSessionBean produitBean;
    
    // Créer une nouvelle commande
    public Commande creerCommande(String clientId, List<LigneCommande> lignes) {
        Client client = em.find(Client.class, clientId);
        if (client == null) {
            throw new IllegalArgumentException("Client introuvable");
        }
        
        String idCommande = "CMD-" + UUID.randomUUID().toString().substring(0, 8);
        Commande commande = new Commande(idCommande, client);
        
        for (LigneCommande ligne : lignes) {
            Produit produit = ligne.getProduit();
            if (!produit.isAvailable(ligne.getQuantite())) {
                throw new IllegalArgumentException("Stock insuffisant pour " + produit.getNomP());
            }
            ligne.setIdLC("LC-" + UUID.randomUUID().toString().substring(0, 8));
            commande.ajouterLigne(ligne);
        }
        
        commande.lancerCommande();
        em.persist(commande);
        
        // Réduire le stock des produits
        for (LigneCommande ligne : commande.getLignesCommande()) {
            produitBean.reduireStock(ligne.getProduit().getId(), ligne.getQuantite());
        }
        
        return commande;
    }
    
    // Trouver une commande
    public Commande trouverCommande(String id) {
        return em.find(Commande.class, id);
    }
    
    // Lister toutes les commandes
    public List<Commande> listerCommandes() {
        return em.createNamedQuery("Commande.findAll", Commande.class)
                .getResultList();
    }
    
    // Lister les commandes d'un client
    public List<Commande> listerCommandesClient(String clientId) {
        return em.createNamedQuery("Commande.findByClient", Commande.class)
                .setParameter("clientId", clientId)
                .getResultList();
    }
    
    // Mettre à jour le statut
    public void modifierStatut(String idCommande, String statut) {
        Commande commande = trouverCommande(idCommande);
        if (commande != null) {
            commande.setStatut(statut);
            em.merge(commande);
        }
    }
}