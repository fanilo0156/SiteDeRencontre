<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.rencontre.model.Preference" %>

<%
    Integer userId = (Integer) session.getAttribute("userId");

    if (userId == null) {
        response.sendRedirect(request.getContextPath() + "/pages/auth/login.jsp");
        return;
    }

    Preference preference = (Preference) request.getAttribute("preference");

    String genreRecherche = preference != null && preference.getGenreRecherche() != null ? preference.getGenreRecherche() : "";
    int ageMin = preference != null && preference.getAgeMin() > 0 ? preference.getAgeMin() : 18;
    int ageMax = preference != null && preference.getAgeMax() > 0 ? preference.getAgeMax() : 35;
    String regionPreferee = preference != null && preference.getRegionPreferee() != null ? preference.getRegionPreferee() : "";
    String villePreferee = preference != null && preference.getVillePreferee() != null ? preference.getVillePreferee() : "";
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Mes préférences - Site de Rencontre</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">
</head>
<body>

<div class="page-container">
    <div class="dashboard-card">
        <h1>Mes préférences</h1>
        <p>Définissez le type de personne que vous souhaitez rencontrer.</p>

        <% if (request.getAttribute("success") != null) { %>
            <div class="alert alert-success">
                <%= request.getAttribute("success") %>
            </div>
        <% } %>

        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-error">
                <%= request.getAttribute("error") %>
            </div>
        <% } %>

        <form action="<%= request.getContextPath() %>/preferences" method="post" class="profile-form" autocomplete="off">

            <div class="form-group">
                <label>Genre recherché *</label>
                <select name="genre_recherche" required>
                    <option value="">-- Choisir --</option>
                    <option value="Homme" <%= "Homme".equals(genreRecherche) ? "selected" : "" %>>Homme</option>
                    <option value="Femme" <%= "Femme".equals(genreRecherche) ? "selected" : "" %>>Femme</option>
                    <option value="Tous" <%= "Tous".equals(genreRecherche) ? "selected" : "" %>>Tous</option>
                </select>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label>Âge minimum *</label>
                    <input type="number" name="age_min" min="18" max="99" value="<%= ageMin %>" required>
                </div>

                <div class="form-group">
                    <label>Âge maximum *</label>
                    <input type="number" name="age_max" min="18" max="99" value="<%= ageMax %>" required>
                </div>
            </div>

            <div class="form-group">
                <label>Région souhaitée</label>
                <input
                    type="text"
                    name="region_preferee"
                    value="<%= regionPreferee %>"
                    placeholder="Ex: Fianarantsoa, Antananarivo, Toamasina"
                >
            </div>

            <div class="form-group">
                <label>Ville souhaitée</label>
                <input
                    type="text"
                    name="ville_preferee"
                    value="<%= villePreferee %>"
                    placeholder="Ex: Antsirabe, Majunga, Toliara"
                >
            </div>

            <button type="submit" class="btn-primary">Enregistrer mes préférences</button>
        </form>

        <div class="back-link">
            <a href="<%= request.getContextPath() %>/pages/user/dashboard.jsp">← Retour au tableau de bord</a>
        </div>
    </div>
</div>

<script>
    setTimeout(function () {
        const alerts = document.querySelectorAll('.alert');
        alerts.forEach(function(alert) {
            alert.style.display = 'none';
        });
    }, 3000);
</script>

</body>
</html>