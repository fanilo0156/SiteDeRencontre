<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Inscription - Site de Rencontre</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">
</head>
<body>

<div class="auth-container">
    <div class="auth-card">
        <h1>Créer un compte</h1>
        <p>Complétez vos informations pour trouver une personne compatible.</p>

        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-error">
                <%= request.getAttribute("error") %>
            </div>
        <% } %>

        <form action="<%= request.getContextPath() %>/register" method="post" autocomplete="off">

            <div class="form-group">
                <label>Nom complet *</label>
                <input type="text" name="nom" value="<%= request.getParameter("nom") != null ? request.getParameter("nom") : "" %>" required>
            </div>

            <div class="form-group">
                <label>Email *</label>
                <input type="email" name="email" value="<%= request.getParameter("email") != null ? request.getParameter("email") : "" %>" required>
            </div>

            <div class="form-group">
                <label>Mot de passe *</label>
                <input type="password" name="password" required>
            </div>

            <div class="form-group">
                <label>Genre *</label>
                <select name="genre" required>
                    <option value="">-- Choisir --</option>
                    <option value="Homme" <%= "Homme".equals(request.getParameter("genre")) ? "selected" : "" %>>Homme</option>
                    <option value="Femme" <%= "Femme".equals(request.getParameter("genre")) ? "selected" : "" %>>Femme</option>
                </select>
            </div>

            <div class="form-group">
                <label>Date de naissance *</label>
                <input 
                    type="date" 
                    name="date_naissance" 
                    required 
                    max="<%= java.time.LocalDate.now().minusYears(18) %>"
                    value="<%= request.getParameter("date_naissance") != null ? request.getParameter("date_naissance") : "" %>"
                >
            </div>

            <div class="form-group">
                <label>Région / Origine</label>
                <input type="text" name="region" value="<%= request.getParameter("region") != null ? request.getParameter("region") : "" %>" placeholder="Ex: Fianarantsoa">
            </div>

            <div class="form-group">
                <label>Ville</label>
                <input type="text" name="ville" value="<%= request.getParameter("ville") != null ? request.getParameter("ville") : "" %>" placeholder="Ex: Antananarivo">
            </div>

            <button type="submit" class="btn-primary">S'inscrire</button>

            <p class="auth-link">
                Déjà inscrit ?
                <a href="<%= request.getContextPath() %>/pages/auth/login.jsp">Se connecter</a>
            </p>
        </form>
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