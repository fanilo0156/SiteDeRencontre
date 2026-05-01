package com.rencontre.servlet;

import com.rencontre.dao.NotificationDAO;
import com.rencontre.model.Notification;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/notifications")
public class NotificationServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private NotificationDAO notificationDAO = new NotificationDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/pages/auth/login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        List<Notification> notifications = notificationDAO.findByUserId(userId);
        int unreadCount = notificationDAO.countUnread(userId);

        request.setAttribute("notifications", notifications);
        request.setAttribute("unreadCount", unreadCount);

        notificationDAO.markAllAsRead(userId);

        request.getRequestDispatcher("/pages/user/notifications.jsp").forward(request, response);
    }
}