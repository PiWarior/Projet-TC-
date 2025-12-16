package com.ecommerce.web.servlets;

import com.ecommerce.session.ProduitSessionBean;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/produits")
public class ProduitServlet extends HttpServlet {

    @EJB
    private ProduitSessionBean produitBean;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute(
            "produits",
            produitBean.listerProduitsDisponibles()
        );

        request.getRequestDispatcher("/shopping.jsp")
               .forward(request, response);
    }
}
