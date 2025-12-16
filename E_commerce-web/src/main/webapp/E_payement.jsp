<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Paiement en ligne</title>
    <style>
        body { font-family: Arial; margin: 20px; background: #f4f4f4; }
        .header { background: #28a745; color: white; padding: 20px; text-align: center; }
        .container { background: white; padding: 40px; max-width: 600px; margin: 20px auto; border-radius: 8px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        .form-group { margin-bottom: 20px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; color: #333; }
        input { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 5px; box-sizing: border-box; }
        .total-box { background: #e7f3ff; padding: 20px; border-radius: 5px; text-align: center; margin-bottom: 30px; }
        .total-amount { font-size: 32px; color: #007bff; font-weight: bold; }
        .btn { background: #28a745; color: white; padding: 15px 30px; border: none; border-radius: 5px; cursor: pointer; width: 100%; font-size: 18px; }
        .btn:hover { background: #218838; }
        .security-note { text-align: center; color: #6c757d; font-size: 12px; margin-top: 20px; }
    </style>
</head>
<body>
    <%
        String totalStr = request.getParameter("total");
        double total = 0.0;
        if (totalStr != null) {
            try {
                total = Double.parseDouble(totalStr);
            } catch (NumberFormatException e) {
                total = 0.0;
            }
        }
    %>
    
    <div class="header">
        <h1>💳 Paiement sécurisé</h1>
    </div>
    
    <div class="container">
        <div class="total-box">
            <p style="margin: 0; color: #666;">Montant à payer</p>
            <div class="total-amount"><%= String.format("%.2f", total) %> DA</div>
        </div>
        
        <form action="traiterPaiement.jsp" method="post">
            <input type="hidden" name="montant" value="<%= total %>">
            
            <div class="form-group">
                <label>Numéro de compte bancaire</label>
                <input type="text" name="numeroCompte" placeholder="Ex: 123456789" required>
            </div>
            
            <div class="form-group">
                <label>Code PIN</label>
                <input type="password" name="pin" placeholder="Entrez votre PIN" required>
            </div>
            
            <button type="submit" class="btn">Confirmer le paiement</button>
        </form>
        
        <div class="security-note">
            🔒 Vos informations bancaires sont sécurisées et cryptées
        </div>
    </div>
</body>
</html>