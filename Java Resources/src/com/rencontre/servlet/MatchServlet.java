package com.rencontre.servlet;

import com.rencontre.dao.UserDAO;
import com.rencontre.dao.PreferenceDAO;
import com.rencontre.dao.InterestDAO;
import com.rencontre.model.User;
import com.rencontre.model.Preference;
import com.rencontre.model.MatchResult;
import com.rencontre.service.MatchingService;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/matches")
public class MatchServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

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

        int userId = (Integer) session.getAttribute("userId");

        User currentUser = userDAO.findById(userId);
        Preference preference = preferenceDAO.findByUserId(userId);

        if (preference == null) {
            request.setAttribute("error", "Veuillez d'abord completer vos preferences avant de voir les suggestions.");
            request.getRequestDispatcher("/pages/user/matches.jsp").forward(request, response);
            return;
        }

        List<User> candidates = userDAO.findAllExceptCurrentUser(userId);

        List<MatchResult> suggestions = matchingService.genererSuggestions(
                currentUser,
                preference,
                candidates,
                interestDAO
        );

        request.setAttribute("suggestions", suggestions);
        request.getRequestDispatcher("/pages/user/matches.jsp").forward(request, response);
    }
}
