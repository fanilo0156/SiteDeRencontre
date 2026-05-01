<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%
    Integer userId = (Integer) session.getAttribute("userId");
    String userNom = (String) session.getAttribute("userNom");
    String userStatut = (String) session.getAttribute("userStatut");

    if (userId == null) {
        response.sendRedirect(request.getContextPath() + "/pages/auth/login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard - Site de Rencontre</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">
</head>
<body>

<div class="page-container">
    <div class="dashboard-card">
        <h1>Bienvenue, <%= userNom %></h1>
        <p>Votre statut actuel : <strong><%= userStatut %></strong></p>

        <div class="dashboard-links">
            <a href="<%= request.getContextPath() %>/profile">Mon profil</a>
            <a href="<%= request.getContextPath() %>/preferences">Mes préférences</a>
            <a href="<%= request.getContextPath() %>/matches">Suggestions</a>
            <a href="<%= request.getContextPath() %>/pages/user/notifications.jsp">Notifications</a>
            <a href="<%= request.getContextPath() %>/logout">Déconnexion</a>
        </div>
    </div>
</div>

</body>
</html>
