package com.ecommerce.session;

import com.ecommerce.entities.Client;
import com.ecommerce.entities.Produit;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.ejb.EJB;

@Singleton
@Startup
public class InitDataBean {
    
    @EJB
    private ClientSessionBean clientBean;
    
    @EJB
    private ProduitSessionBean produitBean;
    
    @PostConstruct
    public void init() {
        System.out.println("========== INITIALISATION DES DONNÉES ==========");
        
        try {
            // Créer des clients
            Client client1 = new Client("C001", "Ahmed Benali", "ahmed@email.com", "123456");
            clientBean.creerClient(client1);
            
            Client client2 = new Client("C002", "Fatima Saidi", "fatima@email.com", "123456");
            clientBean.creerClient(client2);
            
            // Créer des produits
            Produit p1 = new Produit("P001", "Laptop HP", "Ordinateur portable HP 15 pouces", 85000.0, 10);
            produitBean.creerProduit(p1);
            
            Produit p2 = new Produit("P002", "Smartphone Samsung", "Samsung Galaxy A54 128GB", 45000.0, 20);
            produitBean.creerProduit(p2);
            
            Produit p3 = new Produit("P003", "Tablette iPad", "Apple iPad 10.2 pouces", 65000.0, 15);
            produitBean.creerProduit(p3);
            
            Produit p4 = new Produit("P004", "Casque Bluetooth", "Sony WH-1000XM4", 35000.0, 30);
            produitBean.creerProduit(p4);
            
            Produit p5 = new Produit("P005", "Souris Gaming", "Logitech G502 HERO", 8500.0, 50);
            produitBean.creerProduit(p5);
            
            System.out.println("✅ Données initialisées avec succès !");
            System.out.println("✅ 2 clients créés");
            System.out.println("✅ 5 produits créés");
            
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de l'initialisation : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
