<%@page import="com.ecommerce.entities.*"%>
<%@page import="com.ecommerce.session.*"%>
<%@page import="java.util.*"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="jakarta.ejb.EJB"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Panier</title>
    <style>
        body { font-family: Arial; margin: 20px; background: #f4f4f4; }
        .header { background: #007bff; color: white; padding: 20px; text-align: center; }
        .container { background: white; padding: 30px; max-width: 800px; margin: 20px auto; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        table { width: 100%; border-collapse: collapse; margin: 20px 0; }
        th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }
        th { background: #007bff; color: white; }
        .total { font-size: 24px; font-weight: bold; color: #28a745; text-align: right; margin-top: 20px; }
        .btn { background: #28a745; color: white; padding: 12px 30px; border: none; border-radius: 5px; cursor: pointer; font-size: 16px; }
        .btn:hover { background: #218838; }
        .btn-secondary { background: #6c757d; margin-right: 10px; }
        .btn-secondary:hover { background: #5a6268; }
        .actions { text-align: right; margin-top: 20px; }
        .empty { text-align: center; padding: 40px; color: #6c757d; }
    </style>
</head>
<body>
    <%!
        @EJB
        private ProduitSessionBean produitBean;
        @EJB
        private CommandeSessionBean commandeBean;
    %>
    
    <%
        // Gestion du panier en session
        Map<String, Integer> panier = (Map<String, Integer>) session.getAttribute("panier");
        if (panier == null) {
            panier = new HashMap<>();
            session.setAttribute("panier", panier);
        }
        
        // Ajouter un produit au panier
        String produitId = request.getParameter("produitId");
        String quantiteStr = request.getParameter("quantite");
        
        if (produitId != null && quantiteStr != null) {
            try {
                int quantite = Integer.parseInt(quantiteStr);
                panier.put(produitId, panier.getOrDefault(produitId, 0) + quantite);
            } catch (NumberFormatException e) {
                // Ignorer
            }
        }
        
        // Calculer le total
        double total = 0.0;
    %>
    
    <div class="header">
        <h1>🛒 Votre Panier</h1>
    </div>
    
    <div class="container">
        <% if (panier.isEmpty()) { %>
            <div class="empty">
                <h2>Votre panier est vide</h2>
                <p>Ajoutez des produits depuis la boutique</p>
                <br>
                <a href="shopping.jsp" class="btn">Retour à la boutique</a>
            </div>
        <% } else { %>
            <table>
                <thead>
                    <tr>
                        <th>Produit</th>
                        <th>Prix unitaire</th>
                        <th>Quantité</th>
                        <th>Sous-total</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        for (Map.Entry<String, Integer> entry : panier.entrySet()) {
                            Produit p = produitBean.trouverProduit(entry.getKey());
                            if (p != null) {
                                int quantite = entry.getValue();
                                double sousTotal = p.getPrixUnitaire() * quantite;
                                total += sousTotal;
                    %>
                    <tr>
                        <td><%= p.getNomP() %></td>
                        <td><%= String.format("%.2f", p.getPrixUnitaire()) %> DA</td>
                        <td><%= quantite %></td>
                        <td><%= String.format("%.2f", sousTotal) %> DA</td>
                    </tr>
                    <%
                            }
                        }
                    %>
                </tbody>
            </table>
            
            <div class="total">
                Total: <%= String.format("%.2f", total) %> DA
            </div>
            
            <div class="actions">
                <a href="shopping.jsp" class="btn btn-secondary">Continuer mes achats</a>
                <form action="E_payement.jsp" method="post" style="display: inline;">
                    <input type="hidden" name="total" value="<%= total %>">
                    <button type="submit" class="btn">Passer au paiement</button>
                </form>
            </div>
        <% } %>
    </div>
</body>
</html>