package com.ecommerce.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;

@Entity
@Table(name = "PRODUIT")
@NamedQueries({
    @NamedQuery(
        name = "Produit.findAll",
        query = "SELECT p FROM Produit p"
    ),
    @NamedQuery(
        name = "Produit.findById",
        query = "SELECT p FROM Produit p WHERE p.id = :id"
    ),
    @NamedQuery(
        name = "Produit.findAvailable",
        query = "SELECT p FROM Produit p WHERE p.quantiteDisponible > 0"
    )
})
public class Produit implements Serializable {

    private static final long serialVersionUID = 1L;

    // ================= ATTRIBUTS =================

    @Id
    @Column(length = 50)
    private String id;

    @Column(nullable = false, length = 100)
    private String nomP;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private Double prixUnitaire;

    @Column(nullable = false)
    private Integer quantiteDisponible;

    @OneToMany(mappedBy = "produit",
               cascade = CascadeType.ALL,
               fetch = FetchType.LAZY)
    private List<LigneCommande> lignesCommande = new ArrayList<>();

    // ================= CONSTRUCTEURS =================

    public Produit() {
    }

    public Produit(String id,
                   String nomP,
                   String description,
                   Double prixUnitaire,
                   Integer quantiteDisponible) {
        this.id = id;
        this.nomP = nomP;
        this.description = description;
        this.prixUnitaire = prixUnitaire;
        this.quantiteDisponible = quantiteDisponible;
    }

    // ================= GETTERS / SETTERS =================

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNomP() {
        return nomP;
    }

    public void setNomP(String nomP) {
        this.nomP = nomP;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(Double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public Integer getQuantiteDisponible() {
        return quantiteDisponible;
    }

    public void setQuantiteDisponible(Integer quantiteDisponible) {
        this.quantiteDisponible = quantiteDisponible;
    }

    public List<LigneCommande> getLignesCommande() {
        return lignesCommande;
    }

    // ================= MÉTHODES MÉTIER =================

    public boolean isAvailable(int quantite) {
        return quantiteDisponible >= quantite;
    }

    public void reduceStock(int quantite) {
        if (!isAvailable(quantite)) {
            throw new IllegalArgumentException(
                "Stock insuffisant pour le produit : " + nomP
            );
        }
        quantiteDisponible -= quantite;
    }

    public void addStock(int quantite) {
        quantiteDisponible += quantite;
    }

    // ================= EQUALS / HASHCODE =================

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Produit other = (Produit) obj;
        return id != null && id.equals(other.id);
    }

    // ================= TOSTRING =================

    @Override
    public String toString() {
        return "Produit{" +
               "id='" + id + '\'' +
               ", nomP='" + nomP + '\'' +
               ", prixUnitaire=" + prixUnitaire +
               ", quantiteDisponible=" + quantiteDisponible +
               '}';
    }
}
