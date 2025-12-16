<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ajouter un produit</title>
    <style>
        body {
            font-family: Arial, sans-serif;
        }
        form {
            width: 300px;
            margin: 20px auto;
            padding: 15px;
            border: 1px solid #ccc;
        }
        input, textarea, button {
            width: 100%;
            margin-top: 10px;
        }
    </style>
</head>
<body>

<h2 align="center">➕ Ajouter un produit</h2>

<form action="ajouterProduit" method="post">

    <label>Nom du produit</label>
    <input type="text" name="nom" required>

    <label>Description</label>
    <textarea name="description"></textarea>

    <label>Prix (DA)</label>
    <input type="number" name="prix" step="0.01" required>

    <label>Quantité</label>
    <input type="number" name="stock" required>

    <button type="submit">Enregistrer</button>
</form>

<br>

<div align="center">
    <a href="produits">
        <button type="button">⬅ Retour à la liste des produits</button>
    </a>
    <br><br>
    <a href="index.jsp">
        <button type="button">🏠 Retour à l’accueil</button>
    </a>
</div>

</body>
</html>
