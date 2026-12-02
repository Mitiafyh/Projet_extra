<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Insertion patient</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="topbar">
            <h1>Formulaire d'insertion patient</h1>
            <a class="btn" href="${pageContext.request.contextPath}/patientList">Retour à la liste</a>
        </div>

        <form action="${pageContext.request.contextPath}/register" method="post">
            <div class="form-group">
                <label for="nom">Nom:</label>
                <input type="text" id="nom" name="nom" required>
            </div>
            <div class="form-group">
                <label for="prenom">Prenom:</label>
                <input type="text" id="prenom" name="prenom" required>
            </div>
            <div class="form-group">
                <label for="dateDeNaissance">Date de naissance:</label>
                <input type="date" id="dateDeNaissance" name="dateDeNaissance" required>
            </div>
            <div class="form-group">
                <label for="lieuDeNaissance">Lieu de naissance:</label>
                <input type="text" id="lieuDeNaissance" name="lieuDeNaissance" required>
            </div>
            <div class="form-group">
                <label for="idSexe">Sexe:</label>
                <select id="idSexe" name="patient.sexe.id" required>
                    <option value="">Sélectionnez un sexe</option>
                    <c:forEach var="s" items="${sexe}">
                        <option value="${s.id}">${s.libelle}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="form-group">
                <label for="nationalite">Nationalité:</label>
                <input type="text" id="nationalite" name="nationalite" required>
            </div>
            <div class="form-group">
                <label for="telephone">Téléphone:</label>
                <input type="text" id="telephone" name="telephone" required>
            </div>
            <div class="form-group">
                <label for="adresse">Adresse:</label>
                <input type="text" id="adresse" name="adresse" required>
            </div>

            <button type="submit" class="btn">Enregistrer</button>
        </form>

        <% if (request.getAttribute("message") != null) { %>
            <p class="msg-success"><%= request.getAttribute("message") %></p>
        <% } %>
        <% if (request.getAttribute("erreur") != null) { %>
            <p class="msg-error"><%= request.getAttribute("erreur") %></p>
        <% } %>
    </div>
</body>
</html>