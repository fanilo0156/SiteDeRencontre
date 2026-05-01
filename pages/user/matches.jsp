<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.rencontre.model.MatchResult" %>
<%@ page import="com.rencontre.model.User" %>

<%
    Integer userId = (Integer) session.getAttribute("userId");

    if (userId == null) {
        response.sendRedirect(request.getContextPath() + "/pages/auth/login.jsp");
        return;
    }

    List<MatchResult> suggestions = (List<MatchResult>) request.getAttribute("suggestions");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Suggestions - Site de Rencontre</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">
</head>
<body>

<div class="page-container">
    <div class="dashboard-card">
        <h1>Suggestions de rencontre</h1>
        <p>Les profils sont classés selon votre score de compatibilité.</p>

        <% if ("request_sent".equals(request.getParameter("success"))) { %>
            <div class="alert alert-success">
                Demande envoyée avec succès. Elle est maintenant en attente de validation.
            </div>
        <% } %>

        <% if ("request_exists".equals(request.getParameter("error"))) { %>
            <div class="alert alert-error">
                Une demande existe déjà entre vous et cette personne.
            </div>
        <% } %>

        <% if ("self".equals(request.getParameter("error"))) { %>
            <div class="alert alert-error">
                Vous ne pouvez pas envoyer une demande à vous-même.
            </div>
        <% } %>

        <% if ("sender_not_available".equals(request.getParameter("error"))) { %>
            <div class="alert alert-error">
                Vous n’êtes pas disponible pour envoyer une nouvelle demande.
            </div>
        <% } %>

        <% if ("receiver_not_available".equals(request.getParameter("error"))) { %>
            <div class="alert alert-error">
                Cette personne n’est plus disponible.
            </div>
        <% } %>

        <% if ("user_not_found".equals(request.getParameter("error"))) { %>
            <div class="alert alert-error">
                Utilisateur introuvable.
            </div>
        <% } %>

        <% if ("request_failed".equals(request.getParameter("error"))) { %>
            <div class="alert alert-error">
                Erreur lors de l’envoi de la demande.
            </div>
        <% } %>

        <% if ("notification_failed".equals(request.getParameter("error"))) { %>
            <div class="alert alert-error">
                La demande a été créée, mais la notification n’a pas été envoyée.
            </div>
        <% } %>

        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-error">
                <%= request.getAttribute("error") %>
            </div>

            <div class="back-link">
                <a href="<%= request.getContextPath() %>/preferences">Compléter mes préférences</a>
            </div>
        <% } %>

        <% if (suggestions != null && !suggestions.isEmpty()) { %>

            <div class="match-list">
                <% 
                    for (MatchResult result : suggestions) {
                        User candidate = result.getUser();
                        int score = result.getScore();
                %>

                    <div class="match-card">
                        <div class="match-header">
                            <div class="avatar-circle small-avatar">
                                <%= candidate.getNom() != null && candidate.getNom().length() > 0 ? candidate.getNom().substring(0, 1).toUpperCase() : "U" %>
                            </div>

                            <div>
                                <h2><%= candidate.getNom() %></h2>
                                <p>
                                    <%= candidate.getGenre() %> • 
                                    <%= candidate.getAge() > 0 ? candidate.getAge() + " ans" : "Âge non renseigné" %>
                                </p>
                            </div>
                        </div>

                        <div class="match-info">
                            <p>Région : <strong><%= candidate.getRegion() != null ? candidate.getRegion() : "Non renseignée" %></strong></p>
                            <p>Ville : <strong><%= candidate.getVille() != null ? candidate.getVille() : "Non renseignée" %></strong></p>
                            <p>Statut : <strong><%= candidate.getStatut() %></strong></p>
                        </div>

                        <div class="score-box">
                            <span>Compatibilité</span>
                            <strong><%= score %>%</strong>
                        </div>

                        <div class="score-bar">
                            <div class="score-fill" style="width: <%= score %>%;"></div>
                        </div>

                        <div class="match-actions">
                            <a class="btn-secondary" 
                               href="<%= request.getContextPath() %>/view-profile?id=<%= candidate.getId() %>">
                               Voir profil
                            </a>

                            <a class="btn-primary-link" 
                               href="<%= request.getContextPath() %>/send-match-request?receiverId=<%= candidate.getId() %>">
                               Envoyer demande
                            </a>
                        </div>
                    </div>

                <% } %>
            </div>

        <% } else if (request.getAttribute("error") == null) { %>

            <div class="empty-state">
                <h2>Aucun correspondant trouvé</h2>
                <p>Essayez de modifier vos préférences ou d’ajouter plus de centres d’intérêt.</p>
                <a href="<%= request.getContextPath() %>/preferences">Modifier mes préférences</a>
            </div>

        <% } %>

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