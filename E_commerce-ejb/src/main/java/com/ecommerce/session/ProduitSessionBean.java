package com.ecommerce.session;

import com.ecommerce.entities.Produit;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class ProduitSessionBean {
    
    @PersistenceContext(unitName = "E_commerce-ejbPU")
    private EntityManager em;
    
    // Créer un nouveau produit
    public void creerProduit(Produit produit) {
        em.persist(produit);
    }
    
    // Trouver un produit par ID
    public Produit trouverProduit(String id) {
        return em.find(Produit.class, id);
    }
    
    // Lister tous les produits
    public List<Produit> listerProduits() {
        return em.createNamedQuery("Produit.findAll", Produit.class)
                .getResultList();
    }
    
    // Lister les produits disponibles
    public List<Produit> listerProduitsDisponibles() {
        return em.createNamedQuery("Produit.findAvailable", Produit.class)
                .getResultList();
    }
    
    // Mettre à jour un produit
    public void modifierProduit(Produit produit) {
        em.merge(produit);
    }
    
    // Supprimer un produit
    public void supprimerProduit(String id) {
        Produit produit = trouverProduit(id);
        if (produit != null) {
            em.remove(produit);
        }
    }
    
    // Réduire le stock
    public void reduireStock(String idProduit, int quantite) {
        Produit produit = trouverProduit(idProduit);
        if (produit != null) {
            produit.reduceStock(quantite);
            em.merge(produit);
        }
    }
}