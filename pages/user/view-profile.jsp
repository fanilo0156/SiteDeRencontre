<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.rencontre.model.User" %>
<%@ page import="com.rencontre.model.Interest" %>
<%@ page import="java.util.List" %>

<%
    Integer userId = (Integer) session.getAttribute("userId");

    if (userId == null) {
        response.sendRedirect(request.getContextPath() + "/pages/auth/login.jsp");
        return;
    }

    User candidate = (User) request.getAttribute("candidate");
    List<Interest> allInterests = (List<Interest>) request.getAttribute("allInterests");
    List<Integer> candidateInterestIds = (List<Integer>) request.getAttribute("candidateInterestIds");

    if (candidate == null) {
        response.sendRedirect(request.getContextPath() + "/matches");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Profil - Site de Rencontre</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">
</head>
<body>

<div class="page-container">
    <div class="dashboard-card">
        <h1>Profil de <%= candidate.getNom() %></h1>

        <div class="profile-summary">
            <div class="avatar-circle">
                <%= candidate.getNom() != null && candidate.getNom().length() > 0 ? candidate.getNom().substring(0, 1).toUpperCase() : "U" %>
            </div>

            <div>
                <h2><%= candidate.getNom() %></h2>
                <p>Genre : <strong><%= candidate.getGenre() %></strong></p>
                <p>Âge : <strong><%= candidate.getAge() > 0 ? candidate.getAge() + " ans" : "Non renseigné" %></strong></p>
                <p>Région : <strong><%= candidate.getRegion() != null ? candidate.getRegion() : "Non renseignée" %></strong></p>
                <p>Ville : <strong><%= candidate.getVille() != null ? candidate.getVille() : "Non renseignée" %></strong></p>
                <p>Statut : <strong><%= candidate.getStatut() %></strong></p>
            </div>
        </div>

        <div class="profile-info-box">
            <h3>Centres d’intérêt</h3>

            <div class="selected-interests">
                <%
                    boolean hasInterest = false;

                    if (allInterests != null && candidateInterestIds != null) {
                        for (Interest interest : allInterests) {
                            if (candidateInterestIds.contains(interest.getId())) {
                                hasInterest = true;
                %>
                    <span class="interest-badge"><%= interest.getNom() %></span>
                <%
                            }
                        }
                    }

                    if (!hasInterest) {
                %>
                    <p>Aucun centre d’intérêt renseigné.</p>
                <% } %>
            </div>
        </div>

        <div class="match-actions">
            <a class="btn-secondary" href="<%= request.getContextPath() %>/matches">← Retour aux suggestions</a>

            <a class="btn-primary-link" 
               href="<%= request.getContextPath() %>/send-match-request?receiverId=<%= candidate.getId() %>">
               Envoyer demande
            </a>
        </div>
    </div>
</div>

</body>
</html>
