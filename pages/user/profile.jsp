<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.rencontre.model.User" %>
<%@ page import="java.util.List" %>
<%@ page import="com.rencontre.model.Interest" %>

<%
    Integer userId = (Integer) session.getAttribute("userId");

    if (userId == null) {
        response.sendRedirect(request.getContextPath() + "/pages/auth/login.jsp");
        return;
    }

    User user = (User) request.getAttribute("user");

    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/profile");
        return;
    }

    List<Interest> allInterests = (List<Interest>) request.getAttribute("allInterests");
    List<Integer> userInterestIds = (List<Integer>) request.getAttribute("userInterestIds");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Mon profil - Site de Rencontre</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">
</head>
<body>

<div class="page-container">
    <div class="dashboard-card">
        <h1>Mon profil</h1>
        <p>Consultez et modifiez vos informations personnelles.</p>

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

        <div class="profile-summary">
            <div class="avatar-circle">
                <%= user.getNom() != null && user.getNom().length() > 0 ? user.getNom().substring(0, 1).toUpperCase() : "U" %>
            </div>

            <div>
                <h2><%= user.getNom() %></h2>
                <p>Email : <strong><%= user.getEmail() %></strong></p>
                <p>Genre : <strong><%= user.getGenre() != null ? user.getGenre() : "Non renseigné" %></strong></p>
                <p>Âge : <strong><%= user.getAge() > 0 ? user.getAge() + " ans" : "Non renseigné" %></strong></p>
                <p>Région : <strong><%= user.getRegion() != null ? user.getRegion() : "Non renseignée" %></strong></p>
                <p>Ville : <strong><%= user.getVille() != null ? user.getVille() : "Non renseignée" %></strong></p>
                <p>Statut : <strong><%= user.getStatut() %></strong></p>
            </div>
        </div>

        <div class="profile-info-box">
            <h3>Mes centres d’intérêt</h3>

            <div class="selected-interests">
                <% 
                    boolean hasSelectedInterest = false;

                    if (allInterests != null && userInterestIds != null) {
                        for (Interest interest : allInterests) {
                            if (userInterestIds.contains(interest.getId())) {
                                hasSelectedInterest = true;
                %>
                    <span class="interest-badge"><%= interest.getNom() %></span>
                <% 
                            }
                        }
                    }

                    if (!hasSelectedInterest) {
                %>
                    <p>Aucun centre d’intérêt sélectionné.</p>
                <% } %>
            </div>
        </div>

        <form action="<%= request.getContextPath() %>/profile" method="post" class="profile-form">

            <div class="form-group">
                <label>Nom complet *</label>
                <input type="text" name="nom" maxlength="100" value="<%= user.getNom() != null ? user.getNom() : "" %>" required>
            </div>

            <div class="form-group">
                <label>Email</label>
                <input type="email" value="<%= user.getEmail() != null ? user.getEmail() : "" %>" disabled>
            </div>

            <div class="form-group">
                <label>Genre *</label>
                <select name="genre" required>
                    <option value="">-- Choisir --</option>
                    <option value="Homme" <%= "Homme".equals(user.getGenre()) ? "selected" : "" %>>Homme</option>
                    <option value="Femme" <%= "Femme".equals(user.getGenre()) ? "selected" : "" %>>Femme</option>
                </select>
            </div>

            <div class="form-group">
                <label>Date de naissance *</label>
                <input type="date" name="date_naissance" value="<%= user.getDateNaissance() != null ? user.getDateNaissance().toString() : "" %>" required>
            </div>

            <div class="form-group">
                <label>Région / Origine *</label>
                <input type="text" name="region" maxlength="100" value="<%= user.getRegion() != null ? user.getRegion() : "" %>" required>
            </div>

            <div class="form-group">
                <label>Ville *</label>
                <input type="text" name="ville" maxlength="100" value="<%= user.getVille() != null ? user.getVille() : "" %>" required>
            </div>

            <div class="form-group">
                <label>Centres d'intérêt</label>

                <div class="interest-grid">
                    <% if (allInterests != null) {
                        for (Interest interest : allInterests) {
                            boolean checked = userInterestIds != null && userInterestIds.contains(interest.getId());
                    %>
                        <label class="interest-item">
                            <input 
                                type="checkbox" 
                                name="interests" 
                                value="<%= interest.getId() %>"
                                <%= checked ? "checked" : "" %>
                            >
                            <span><%= interest.getNom() %></span>
                        </label>
                    <%
                        }
                    } %>
                </div>
            </div>

            <div class="form-group">
                <label>Autres centres d'intérêt</label>
                <input 
                    type="text" 
                    name="custom_interests" 
                    placeholder="Ex: photographie, théâtre, randonnée"
                >
                <small>Séparez plusieurs centres d'intérêt par une virgule.</small>
            </div>

            <button type="submit" class="btn-primary">Enregistrer les modifications</button>
        </form>

        <div class="back-link">
            <a href="<%= request.getContextPath() %>/pages/user/dashboard.jsp">← Retour au tableau de bord</a>
        </div>
    </div>
</div>

</body>
</html>
