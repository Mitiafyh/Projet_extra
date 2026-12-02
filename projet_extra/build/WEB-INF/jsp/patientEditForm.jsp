<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Modification patient</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="topbar">
            <h1>Formulaire de modification patient</h1>
            <a class="btn" href="${pageContext.request.contextPath}/patientList">Retour à la liste</a>
        </div>

        <form action="${pageContext.request.contextPath}/registerEdit" method="post">
            <input type="hidden" name="id" value="${patient.id}">
            <div class="form-group">
                <label for="nom">Nom:</label>
                <input type="text" id="nom" name="nom" value="${patient.nom}" required>
            </div>
            <div class="form-group">
                <label for="prenom">Prenom:</label>
                <input type="text" id="prenom" name="prenom" value="${patient.prenom}" required>
            </div>
            <div class="form-group">
                <label for="dateDeNaissance">Date de naissance:</label>
                <input type="date" id="dateDeNaissance" name="dateDeNaissance" value="${patient.dateDeNaissance}" required>
            </div>
            <div class="form-group">
                <label for="lieuDeNaissance">Lieu de naissance:</label>
                <input type="text" id="lieuDeNaissance" name="lieuDeNaissance" value="${patient.lieuDeNaissance}" required>
            </div>
            <div class="form-group">
                <label for="idSexe">Sexe:</label>
                <select id="idSexe" name="patient.sexe.id" required>
                    <option value="">Sélectionnez un sexe</option>
                    <c:forEach var="s" items="${sexe}">
                        <option value="${s.id}" ${patient.sexe != null && patient.sexe.id == s.id ? 'selected' : ''}>${s.libelle}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="form-group">
                <label for="nationalite">Nationalité:</label>
                <input type="text" id="nationalite" name="nationalite" value="${patient.nationalite}" required>
            </div>
            <div class="form-group">
                <label for="telephone">Téléphone:</label>
                <input type="text" id="telephone" name="telephone" value="${patient.telephone}" required>
            </div>
            <div class="form-group">
                <label for="adresse">Adresse:</label>
                <input type="text" id="adresse" name="adresse" value="${patient.adresse}" required>
            </div>

            <button type="submit" class="btn">Enregistrer</button>
        </form>

        <%
            String msg = request.getParameter("message");
            String err = request.getParameter("erreur");
            if (msg != null && !msg.isEmpty()) {
        %>
            <p class="msg-success"><%= msg %></p>
        <%
            }
            if (err != null && !err.isEmpty()) {
        %>
            <p class="msg-error"><%= err %></p>
        <%
            }
        %>
    </div>
</body>
</html>