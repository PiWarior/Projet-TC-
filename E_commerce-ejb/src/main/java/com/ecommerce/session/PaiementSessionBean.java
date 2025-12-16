package com.ecommerce.session;

import com.ecommerce.entities.Paiement;
import com.ecommerce.entities.Commande;
import jakarta.ejb.Stateless;
import jakarta.ejb.EJB;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.UUID;

@Stateless
public class PaiementSessionBean {
    
    @PersistenceContext(unitName = "E_commerce-ejbPU")
    private EntityManager em;
    
    @EJB
    private CommandeSessionBean commandeBean;
    
    // Initier un paiement
    public Paiement initierPaiement(String idCommande) {
        Commande commande = commandeBean.trouverCommande(idCommande);
        if (commande == null) {
            throw new IllegalArgumentException("Commande introuvable");
        }
        
        if (!"EN_ATTENTE".equals(commande.getStatut())) {
            throw new IllegalStateException("La commande n'est pas en attente");
        }
        
        String idPaiement = "PAY-" + UUID.randomUUID().toString().substring(0, 8);
        Paiement paiement = new Paiement(idPaiement, commande.getTotal(), commande);
        paiement.initierPaiement();
        
        em.persist(paiement);
        commande.setPaiement(paiement);
        em.merge(commande);
        
        return paiement;
    }
    
    // Confirmer un paiement
    public void confirmerPaiement(String idPaiement, String referenceBanque) {
        Paiement paiement = em.find(Paiement.class, idPaiement);
        if (paiement == null) {
            throw new IllegalArgumentException("Paiement introuvable");
        }
        
        paiement.confirmer(referenceBanque);
        em.merge(paiement);
        
        // Mettre à jour le statut de la commande
        commandeBean.modifierStatut(paiement.getCommande().getIdComm(), "PAYEE");
    }
    
    // Refuser un paiement
    public void refuserPaiement(String idPaiement) {
        Paiement paiement = em.find(Paiement.class, idPaiement);
        if (paiement == null) {
            throw new IllegalArgumentException("Paiement introuvable");
        }
        
        paiement.annuler();
        em.merge(paiement);
        
        // Mettre à jour le statut de la commande
        commandeBean.modifierStatut(paiement.getCommande().getIdComm(), "ANNULEE");
    }
    
    // Trouver un paiement
    public Paiement trouverPaiement(String id) {
        return em.find(Paiement.class, id);
    }
    
    // Lister tous les paiements
    public List<Paiement> listerPaiements() {
        return em.createNamedQuery("Paiement.findAll", Paiement.class)
                .getResultList();
    }
    
    // Lister par statut
    public List<Paiement> listerPaiementsParStatut(String statut) {
        return em.createNamedQuery("Paiement.findByStatut", Paiement.class)
                .setParameter("statut", statut)
                .getResultList();
    }
}