<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Connexion - Site de Rencontre</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">
</head>
<body>

<div class="auth-container">
    <div class="auth-card">
        <h1>Connexion</h1>
        <p>Connectez-vous pour accéder à vos suggestions de rencontre.</p>

        <% if ("register".equals(request.getParameter("success"))) { %>
            <div class="alert alert-success">
                Inscription réussie. Vous pouvez maintenant vous connecter.
            </div>
        <% } %>

        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-error">
                <%= request.getAttribute("error") %>
            </div>
        <% } %>

        <form action="<%= request.getContextPath() %>/login" method="post" autocomplete="off">

            <div class="form-group">
                <label>Email *</label>
                <input type="email" name="email" required>
            </div>

            <div class="form-group">
                <label>Mot de passe *</label>
                <input type="password" name="password" required>
            </div>

            <button type="submit" class="btn-primary">Se connecter</button>

            <p class="auth-link">
                Pas encore inscrit ?
                <a href="<%= request.getContextPath() %>/pages/auth/register.jsp">Créer un compte</a>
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
