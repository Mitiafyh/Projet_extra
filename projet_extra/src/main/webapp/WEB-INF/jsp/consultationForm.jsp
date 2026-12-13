<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Document</title>
    </head>
    <body>
        <form action="${pageContext.request.contextPath}/consultationRegister" method="post">
            <label for="daty">Date:</label>
            <input type="datetime-local" id="daty" name="daty" required><br>

            <label for="idMedecin">Médecin:</label>
            <select id="idMedecin" name="consultation.medecin.id" required>
                <option value="">Sélectionnez un médecin</option>
                <c:forEach var="m" items="${medecins}">
                    <option value="${m.id}">${m.nom} ${m.prenom}</option>
                </c:forEach>
            </select><br>

            <label for="idEtablissement">Établissemnet:</label>
            <select id="idEtablissement" name="consultation.etablissement.id" required>
                <option value="">Sélectionnez un établissemnet</option>
                <c:forEach var="e" items="${etablissements}">
                    <option value="${e.id}">${e.libelle}</option>
                </c:forEach>
            </select><br>

            <label for="idPatient">Patient:</label>
            <select id="idPatient" name="consultation.patient.id" required>
                <option value="">Sélectionnez un patient</option>
                <c:forEach var="p" items="${patients}">
                    <option value="${p.id}">${p.nom} ${p.prenom}</option>
                </c:forEach>
            </select><br>
            <br>
            <h3>Paramètre du patient</h3>
            <label for="poids">Poids:</label>
            <input type="number" id="poids" name="poids" step="0.01" required><br>

            <label for="temperature">Temperature:</label>
            <input type="number" id="temperature" name="temperature" step="0.01" required><br>

            <label for="tension">Tension:</label>
            <input type="number" id="tension" name="tension" step="0.01" required><br>

            <label for="pulsation">Pulsation:</label>
            <input type="number" id="pulsation" name="pulsation" step="1" required><br>
            <br>
            <button type="button" id="btnPrescrire" class="btn">Préscrire une ordonance</button>

            <div id="ordonnance-section" style="display: none;">
                <h3>Ordonnance (lignes de prescription)</h3>
                <div id="lignes-ordonnance"></div>
                <button type="button" id="btnAjouterLigne" class="btn">+ Ajouter un médicament</button>
            </div>

            <button type="submit" class="btn">Enregistrer</button>

        </form>


        <script>
            const btnPrescrire = document.getElementById("btnPrescrire");
            const sectionOrdonnance = document.getElementById("ordonnance-section");
            const lignesContainer = document.getElementById("lignes-ordonnance");
            const btnAjouterLigne = document.getElementById("btnAjouterLigne");
            
            function mettreAJourSection() {
                sectionOrdonnance.style.display = lignesContainer.children.length > 0 ? "block" : "none";
            }

            function ajouterLigneOrdonnance() {
                const ligne = document.createElement("div");
                ligne.className = "ligne-ordonnance";
                ligne.innerHTML = `
                <select name="idMedicament" required>
                <option value="">-- Médicament --</option>
                <c:forEach var="med" items="${medicaments}">
                <option value="${med.id}">${med.libelle}</option>
                </c:forEach>
                
                </select>
                <input type="number" name="matin" step="0.01" min="0" placeholder="Matin (optionnel)">
                <input type="number" name="midi" step="0.01" min="0" placeholder="Midi (optionnel)">
                <input type="number" name="soir" step="0.01" min="0" placeholder="Soir (optionnel)">
                <input type="number" name="duree" step="1" min="1" placeholder="Durée (jours)" required>
                <button type="button" class="btn btn-supprimer">Supprimer</button>
                `;
                
                ligne.querySelector(".btn-supprimer").addEventListener("click", () => {
                    ligne.remove();
                    mettreAJourSection();
                });
                
                lignesContainer.appendChild(ligne);
                mettreAJourSection();
            }
            
            btnPrescrire.addEventListener("click", () => {
                sectionOrdonnance.style.display = "block";
                if (lignesContainer.children.length === 0) {
                    ajouterLigneOrdonnance();
                }
            });
            
            btnAjouterLigne.addEventListener("click", ajouterLigneOrdonnance);
        </script>

    </body>
</html>