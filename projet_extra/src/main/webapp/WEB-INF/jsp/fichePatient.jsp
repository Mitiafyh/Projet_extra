<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Fiche patient</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>
    <body>
        <div class="container">
            <div class="topbar">
                <h1>Fiche patient</h1>
                <a class="btn" href="${pageContext.request.contextPath}/patientList">Retour à la liste</a>
            </div>

            <c:choose>
                <c:when test="${not empty patient}">
                    <div class="fiche-details">
                        <p><strong>ID :</strong> ${patient.id}</p>
                        <p><strong>Nom :</strong> ${patient.nom}</p>
                        <p><strong>Prénom :</strong> ${patient.prenom}</p>
                        <p><strong>Date de naissance :</strong> ${patient.dateDeNaissance}</p>
                        <p><strong>Lieu de naissance :</strong> ${patient.lieuDeNaissance}</p>
                        <p><strong>Sexe :</strong> ${patient.sexe.libelle}</p>
                        <p><strong>Nationalité :</strong> ${patient.nationalite}</p>
                        <p><strong>Téléphone :</strong> ${patient.telephone}</p>
                        <p><strong>Adresse :</strong> ${patient.adresse}</p>
                    </div>
                    <img src="http://localhost:77/cdn/patient/${patient.id}/qrcode/${patient.id}-qrcode.jpg" style="width: 30%;">
                </c:when>
                <c:otherwise>
                    <p class="msg-error">Patient introuvable.</p>
                </c:otherwise>
            </c:choose>
        </div>
    </body>
</html>