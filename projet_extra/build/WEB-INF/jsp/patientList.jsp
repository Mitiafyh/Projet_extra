<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Document</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>
    <body>
        <div class="container">
            <div class="topbar">
                <div style="display: flex; flex-wrap: wrap; gap: 10px;">
                    <a class="btn" href="${pageContext.request.contextPath}/patientForm">Nouveau patient</a>
                    <a class="btn" href="${pageContext.request.contextPath}/consultationForm">Nouvelle consultation</a>
                </div>
                <h1>Liste des patients</h1>
                <table border="1">
                    <tr>
                        <th>Nom</th>
                        <th>Prenom</th>
                        <th>Date de naissance</th>
                        <th>Lieu de naissance</th>
                        <th>Sexe</th>
                        <th>Nationalité</th>
                        <th>Telephone</th>
                        <th>Adresse</th>
                        <th>Actions</th>
                    </tr>
                    <c:forEach var="patient" items="${patients}">
                        <tr>
                            <td><a href="${pageContext.request.contextPath}/fichePatient?id=${patient.id}"> ${patient.nom}</a></td>
                            <td>${patient.prenom}</td>
                            <td>${patient.dateDeNaissance}</td>
                            <td>${patient.lieuDeNaissance}</td>
                            <td>${patient.sexe.libelle}</td>
                            <td>${patient.nationalite}</td>
                            <td>${patient.telephone}</td>
                            <td>${patient.adresse}</td>
                            <td>
                                <a class="btn btn-edit" href="${pageContext.request.contextPath}/editPatient?id=${patient.id}">Edit</a>
                                <a class="btn btn-delete" href="${pageContext.request.contextPath}/deletePatient?id=${patient.id}">Delete</a>
                            </td>

                        </tr>
                    </c:forEach>
                </table>
            </div>
        </body>
    </html>