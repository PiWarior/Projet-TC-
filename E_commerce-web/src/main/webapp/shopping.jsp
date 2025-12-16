<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Produits - E-commerce</title>
    <style>
        body {
            font-family: Arial, sans-serif;
        }
        .produit {
            border: 1px solid #ccc;
            padding: 10px;
            margin: 10px 0;
            width: 300px;
        }
    </style>
</head>
<body>

<h1>🛒 Liste des produits disponibles</h1>

<c:if test="${empty produits}">
    <p>Aucun produit disponible.</p>
</c:if>

<c:forEach var="p" items="${produits}">
    <div class="produit">
        <p><strong>Nom :</strong> ${p.nomP}</p>
        <p><strong>Prix :</strong> ${p.prixUnitaire} DA</p>
        <p><strong>Stock :</strong> ${p.quantiteDisponible}</p>


        <form action="commander" method="post">
            <input type="hidden" name="idProduit" value="${p.id}" />
            <button type="submit">Commander</button>
        </form>
    </div>
</c:forEach>

<br>
<a href="index.jsp">⬅ Retour à l’accueil</a>

<a href="ajouterProduit.jsp">
    <button type="button">➕ Ajouter un produit</button>
</a>


</body>
</html>
