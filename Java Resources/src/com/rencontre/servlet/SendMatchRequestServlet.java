package com.rencontre.servlet;

import com.rencontre.dao.MatchDAO;
import com.rencontre.dao.NotificationDAO;
import com.rencontre.dao.UserDAO;
import com.rencontre.dao.PreferenceDAO;
import com.rencontre.dao.InterestDAO;
import com.rencontre.model.User;
import com.rencontre.model.Preference;
import com.rencontre.service.MatchingService;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/send-match-request")
public class SendMatchRequestServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private MatchDAO matchDAO = new MatchDAO();
    private NotificationDAO notificationDAO = new NotificationDAO();
    private UserDAO userDAO = new UserDAO();
    private PreferenceDAO preferenceDAO = new PreferenceDAO();
    private InterestDAO interestDAO = new InterestDAO();
    private MatchingService matchingService = new MatchingService();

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

        int senderId = (Integer) session.getAttribute("userId");

        String receiverIdStr = request.getParameter("receiverId");

        if (receiverIdStr == null || receiverIdStr.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/matches?error=user_not_found");
            return;
        }

        int receiverId;

        try {
            receiverId = Integer.parseInt(receiverIdStr);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/matches?error=user_not_found");
            return;
        }

        if (senderId == receiverId) {
            response.sendRedirect(request.getContextPath() + "/matches?error=self");
            return;
        }

        User sender = userDAO.findById(senderId);
        User receiver = userDAO.findById(receiverId);

        if (sender == null || receiver == null) {
            response.sendRedirect(request.getContextPath() + "/matches?error=user_not_found");
            return;
        }

        if (!"disponible".equalsIgnoreCase(sender.getStatut())) {
            response.sendRedirect(request.getContextPath() + "/matches?error=sender_not_available");
            return;
        }

        if (!"disponible".equalsIgnoreCase(receiver.getStatut())) {
            response.sendRedirect(request.getContextPath() + "/matches?error=receiver_not_available");
            return;
        }

        if (matchDAO.requestExists(senderId, receiverId)) {
            response.sendRedirect(request.getContextPath() + "/matches?error=request_exists");
            return;
        }

        Preference preference = preferenceDAO.findByUserId(senderId);

        if (preference == null) {
            response.sendRedirect(request.getContextPath() + "/preferences");
            return;
        }

        List<Integer> senderInterests = interestDAO.findInterestIdsByUserId(senderId);
        List<Integer> receiverInterests = interestDAO.findInterestIdsByUserId(receiverId);

        int score = matchingService.calculerScore(
                sender,
                receiver,
                preference,
                senderInterests,
                receiverInterests
        );

        boolean created = matchDAO.createPendingRequest(senderId, receiverId, score);

        if (created) {
            String message = sender.getNom() + " vous a envoyé une demande de match.";
            boolean notificationCreated = notificationDAO.createNotification(receiverId, message);

            if (notificationCreated) {
                response.sendRedirect(request.getContextPath() + "/matches?success=request_sent");
            } else {
                response.sendRedirect(request.getContextPath() + "/matches?error=notification_failed");
            }

        } else {
            response.sendRedirect(request.getContextPath() + "/matches?error=request_failed");
        }
    }
}