package com.ecommerce.entities;

import java.io.Serializable;
import jakarta.persistence.*;


@Entity
@Table(name = "LIGNE_COMMANDE")
@NamedQueries({
    @NamedQuery(name = "LigneCommande.findAll", query = "SELECT l FROM LigneCommande l"),
    @NamedQuery(name = "LigneCommande.findByCommande", query = "SELECT l FROM LigneCommande l WHERE l.commande.idComm = :idComm")
})
public class LigneCommande implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @Column(length = 50)
    private String idLC;
    
    @Column(nullable = false)
    private Integer quantite;
    
    @Column(nullable = false)
    private Double prixUnitaire;
    
    // Relation ManyToOne avec Commande
    @ManyToOne
    @JoinColumn(name = "commande_id", nullable = false)
    private Commande commande;
    
    // Relation ManyToOne avec Produit
    @ManyToOne
    @JoinColumn(name = "produit_id", nullable = false)
    private Produit produit;
    
    // Constructeurs
    public LigneCommande() {
        this.quantite = 0;
        this.prixUnitaire = 0.0;
    }
    
    public LigneCommande(String idLC, Produit produit, Integer quantite) {
        this.idLC = idLC;
        this.produit = produit;
        this.quantite = quantite;
        this.prixUnitaire = produit.getPrixUnitaire();
    }
    
    // Getters et Setters
    public String getIdLC() {
        return idLC;
    }
    
    public void setIdLC(String idLC) {
        this.idLC = idLC;
    }
    
    public Integer getQuantite() {
        return quantite;
    }
    
    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }
    
    public Double getPrixUnitaire() {
        return prixUnitaire;
    }
    
    public void setPrixUnitaire(Double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }
    
    public Commande getCommande() {
        return commande;
    }
    
    public void setCommande(Commande commande) {
        this.commande = commande;
    }
    
    public Produit getProduit() {
        return produit;
    }
    
    public void setProduit(Produit produit) {
        this.produit = produit;
        if (produit != null) {
            this.prixUnitaire = produit.getPrixUnitaire();
        }
    }
    
    // Méthodes métier
    public Double getSousTotal() {
        return this.quantite * this.prixUnitaire;
    }
    
    @Override
    public String toString() {
        return "LigneCommande{" + "idLC=" + idLC + ", quantite=" + quantite + 
               ", prixUnitaire=" + prixUnitaire + ", sousTotal=" + getSousTotal() + '}';
    }
    
    @Override
    public int hashCode() {
        return idLC != null ? idLC.hashCode() : 0;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        LigneCommande other = (LigneCommande) obj;
        return idLC != null && idLC.equals(other.idLC);
    }
}