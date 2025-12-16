package com.ecommerce.entities;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.*;


@Entity
@Table(name = "PAIEMENT")
@NamedQueries({
    @NamedQuery(name = "Paiement.findAll", query = "SELECT p FROM Paiement p"),
    @NamedQuery(name = "Paiement.findById", query = "SELECT p FROM Paiement p WHERE p.idPAY = :idPAY"),
    @NamedQuery(name = "Paiement.findByStatut", query = "SELECT p FROM Paiement p WHERE p.statut = :statut")
})
public class Paiement implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @Column(length = 50)
    private String idPAY;
    
    @Column(nullable = false)
    private Double montant;
    
    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false)
    private Date datePaiement;
    
    @Column(nullable = false, length = 20)
    private String statut; // CONFIRME, REFUSE, EN_ATTENTE
    
    @Column(length = 100)
    private String referenceBanque;
    
    // Relation OneToOne avec Commande
    @OneToOne
    @JoinColumn(name = "commande_id", unique = true, nullable = false)
    private Commande commande;
    
    // Constructeurs
    public Paiement() {
        this.statut = "EN_ATTENTE";
        this.datePaiement = new Date();
    }
    
    public Paiement(String idPAY, Double montant, Commande commande) {
        this.idPAY = idPAY;
        this.montant = montant;
        this.commande = commande;
        this.statut = "EN_ATTENTE";
        this.datePaiement = new Date();
    }
    
    // Getters et Setters
    public String getIdPAY() {
        return idPAY;
    }
    
    public void setIdPAY(String idPAY) {
        this.idPAY = idPAY;
    }
    
    public Double getMontant() {
        return montant;
    }
    
    public void setMontant(Double montant) {
        this.montant = montant;
    }
    
    public Date getDatePaiement() {
        return datePaiement;
    }
    
    public void setDatePaiement(Date datePaiement) {
        this.datePaiement = datePaiement;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    public String getReferenceBanque() {
        return referenceBanque;
    }
    
    public void setReferenceBanque(String referenceBanque) {
        this.referenceBanque = referenceBanque;
    }
    
    public Commande getCommande() {
        return commande;
    }
    
    public void setCommande(Commande commande) {
        this.commande = commande;
    }
    
    // Méthodes métier
    public void initierPaiement() {
        this.statut = "EN_ATTENTE";
        this.datePaiement = new Date();
    }
    
    public void confirmer(String reference) {
        this.statut = "CONFIRME";
        this.referenceBanque = reference;
        this.datePaiement = new Date();
        if (this.commande != null) {
            this.commande.setStatutPayee();
        }
    }
    
    public void annuler() {
        this.statut = "REFUSE";
        if (this.commande != null) {
            this.commande.setStatutAnnulee();
        }
    }
    
    @Override
    public String toString() {
        return "Paiement{" + "idPAY=" + idPAY + ", montant=" + montant + 
               ", datePaiement=" + datePaiement + ", statut=" + statut + '}';
    }
    
    @Override
    public int hashCode() {
        return idPAY != null ? idPAY.hashCode() : 0;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Paiement other = (Paiement) obj;
        return idPAY != null && idPAY.equals(other.idPAY);
    }
}