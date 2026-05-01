<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.rencontre.model.Notification" %>

<%
    Integer userId = (Integer) session.getAttribute("userId");

    if (userId == null) {
        response.sendRedirect(request.getContextPath() + "/pages/auth/login.jsp");
        return;
    }

    List<Notification> notifications = (List<Notification>) request.getAttribute("notifications");
    Integer unreadCount = (Integer) request.getAttribute("unreadCount");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Notifications - Site de Rencontre</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/css/style.css">
</head>
<body>

<div class="page-container">
    <div class="dashboard-card">
        <h1>Notifications</h1>

        <p>
            Vous avez 
            <strong><%= unreadCount != null ? unreadCount : 0 %></strong>
            notification(s) non lue(s).
        </p>

        <% if (notifications != null && !notifications.isEmpty()) { %>

            <div class="notification-list">
                <% for (Notification notification : notifications) { %>

                    <div class="notification-card <%= !notification.isRead() ? "notification-unread" : "" %>">
                        <div>
                            <p class="notification-message">
                                <%= notification.getMessage() %>
                            </p>

                            <small>
                                <%= notification.getCreatedAt() != null ? notification.getCreatedAt() : "" %>
                            </small>
                        </div>

                        <% if (!notification.isRead()) { %>
                            <span class="notification-badge">Nouveau</span>
                        <% } else { %>
                            <span class="notification-badge-read">Lu</span>
                        <% } %>
                    </div>

                <% } %>
            </div>

        <% } else { %>

            <div class="empty-state">
                <h2>Aucune notification</h2>
                <p>Vos demandes de match et suggestions apparaîtront ici.</p>
            </div>

        <% } %>

        <div class="back-link">
            <a href="<%= request.getContextPath() %>/pages/user/dashboard.jsp">← Retour au tableau de bord</a>
        </div>
    </div>
</div>

</body>
</html>