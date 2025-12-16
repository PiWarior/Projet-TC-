package com.ecommerce.web.servlets;

import com.ecommerce.entities.Produit;
import com.ecommerce.session.ProduitSessionBean;
import jakarta.ejb.EJB;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.UUID;

@WebServlet("/ajouterProduit")
public class AjouterProduitServlet extends HttpServlet {

    @EJB
    private ProduitSessionBean produitBean;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        Produit p = new Produit();

        // ID unique (OBLIGATOIRE car @Id String)
        p.setId(UUID.randomUUID().toString());

        // Setters CORRECTS selon l'entité
        p.setNomP(req.getParameter("nom"));
        p.setDescription(req.getParameter("description"));
        p.setPrixUnitaire(Double.valueOf(req.getParameter("prix"))
        );
        p.setQuantiteDisponible(Integer.valueOf(req.getParameter("stock"))
        );

        produitBean.creerProduit(p);

        // Retour à la liste
        res.sendRedirect("produits");
    }
}
