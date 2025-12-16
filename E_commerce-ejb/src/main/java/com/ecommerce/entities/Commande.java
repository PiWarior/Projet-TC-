package com.ecommerce.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "COMMANDE")
@NamedQueries({
    @NamedQuery(
        name = "Commande.findAll",
        query = "SELECT c FROM Commande c"
    ),
    @NamedQuery(
        name = "Commande.findById",
        query = "SELECT c FROM Commande c WHERE c.idComm = :idComm"
    ),
    @NamedQuery(
        name = "Commande.findByClient",
        query = "SELECT c FROM Commande c WHERE c.client.id = :clientId"
    ),
    @NamedQuery(
        name = "Commande.findByStatut",
        query = "SELECT c FROM Commande c WHERE c.statut = :statut"
    )
})
public class Commande implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(length = 50)
    private String idComm;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false)
    private Date dateCommande;

    @Column(nullable = false)
    private Double total;

    @Column(nullable = false, length = 20)
    private String statut; // EN_ATTENTE, PAYEE, ANNULEE

    // ================= RELATIONS =================

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @OneToMany(
        mappedBy = "commande",
        cascade = CascadeType.ALL,
        fetch = FetchType.EAGER,
        orphanRemoval = true
    )
    private List<LigneCommande> lignesCommande;

    @OneToOne(
        mappedBy = "commande",
        cascade = CascadeType.ALL,
        fetch = FetchType.LAZY
    )
    private Paiement paiement;

    // ================= CONSTRUCTEURS =================

    public Commande() {
        this.lignesCommande = new ArrayList<>();
        this.total = 0.0;
        this.statut = "EN_ATTENTE";
        this.dateCommande = new Date();
    }

    public Commande(String idComm, Client client) {
        this();
        this.idComm = idComm;
        this.client = client;
    }

    // ================= GETTERS / SETTERS =================

    public String getIdComm() { return idComm; }
    public void setIdComm(String idComm) { this.idComm = idComm; }

    public Date getDateCommande() { return dateCommande; }
    public void setDateCommande(Date dateCommande) {
        this.dateCommande = dateCommande;
    }

    public Double getTotal() { return total; }
    public String getStatut() { return statut; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public List<LigneCommande> getLignesCommande() {
        return lignesCommande;
    }

    public Paiement getPaiement() { return paiement; }
    public void setPaiement(Paiement paiement) {
        this.paiement = paiement;
    }

    // ================= MÉTHODES MÉTIER =================

    public void ajouterLigne(LigneCommande ligne) {
        lignesCommande.add(ligne);
        ligne.setCommande(this);
        calculerTotal();
    }

    public void calculerTotal() {
        total = 0.0;
        for (LigneCommande lc : lignesCommande) {
            total += lc.getSousTotal();
        }
    }

    public void lancerCommande() {
        this.statut = "EN_ATTENTE";
        this.dateCommande = new Date();
        calculerTotal();
    }

    public void setStatutPayee() {
        this.statut = "PAYEE";
    }

    public void setStatutAnnulee() {
        this.statut = "ANNULEE";
    }

    // ================= EQUALS / HASHCODE =================

    @Override
    public int hashCode() {
        return idComm != null ? idComm.hashCode() : 0;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Commande other = (Commande) obj;
        return idComm != null && idComm.equals(other.idComm);
    }

    @Override
    public String toString() {
        return "Commande{" +
                "idComm='" + idComm + '\'' +
                ", dateCommande=" + dateCommande +
                ", total=" + total +
                ", statut='" + statut + '\'' +
                '}';
    }

    public void setStatut(String statut) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
