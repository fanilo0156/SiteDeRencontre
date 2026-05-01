package com.rencontre.servlet;

import com.rencontre.dao.UserDAO;
import com.rencontre.dao.InterestDAO;
import com.rencontre.model.User;
import com.rencontre.model.Interest;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private UserDAO userDAO = new UserDAO();
    private InterestDAO interestDAO = new InterestDAO();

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

        User user = userDAO.findById(userId);
        List<Interest> allInterests = interestDAO.findAll();
        List<Integer> userInterestIds = interestDAO.findInterestIdsByUserId(userId);

        request.setAttribute("user", user);
        request.setAttribute("allInterests", allInterests);
        request.setAttribute("userInterestIds", userInterestIds);

        request.getRequestDispatcher("/pages/user/profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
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

        String nom = request.getParameter("nom");
        String genre = request.getParameter("genre");
        String dateNaissanceStr = request.getParameter("date_naissance");
        String region = request.getParameter("region");
        String ville = request.getParameter("ville");
        String[] interestIds = request.getParameterValues("interests");
        String customInterests = request.getParameter("custom_interests");

        if (nom == null || nom.trim().length() < 2) {
            request.setAttribute("error", "Le nom doit contenir au moins 2 caractères.");
            User user = userDAO.findById(userId);
            request.setAttribute("user", user);
            request.setAttribute("allInterests", interestDAO.findAll());
            request.setAttribute("userInterestIds", interestDAO.findInterestIdsByUserId(userId));
            request.getRequestDispatcher("/pages/user/profile.jsp").forward(request, response);
            return;
        }

        if (genre == null || genre.trim().isEmpty()) {
            request.setAttribute("error", "Veuillez choisir votre genre.");
            User user = userDAO.findById(userId);
            request.setAttribute("user", user);
            request.setAttribute("allInterests", interestDAO.findAll());
            request.setAttribute("userInterestIds", interestDAO.findInterestIdsByUserId(userId));
            request.getRequestDispatcher("/pages/user/profile.jsp").forward(request, response);
            return;
        }

        if (region == null || region.trim().isEmpty()) {
            request.setAttribute("error", "La région est obligatoire pour améliorer le matching.");
            User user = userDAO.findById(userId);
            request.setAttribute("user", user);
            request.setAttribute("allInterests", interestDAO.findAll());
            request.setAttribute("userInterestIds", interestDAO.findInterestIdsByUserId(userId));
            request.getRequestDispatcher("/pages/user/profile.jsp").forward(request, response);
            return;
        }

        if (ville == null || ville.trim().isEmpty()) {
            request.setAttribute("error", "La ville est obligatoire pour améliorer le matching.");
            User user = userDAO.findById(userId);
            request.setAttribute("user", user);
            request.setAttribute("allInterests", interestDAO.findAll());
            request.setAttribute("userInterestIds", interestDAO.findInterestIdsByUserId(userId));
            request.getRequestDispatcher("/pages/user/profile.jsp").forward(request, response);
            return;
        }

        Date dateNaissance = null;

        try {
            if (dateNaissanceStr != null && !dateNaissanceStr.trim().isEmpty()) {
                dateNaissance = Date.valueOf(dateNaissanceStr);

                java.time.LocalDate birthDate = dateNaissance.toLocalDate();
                java.time.LocalDate today = java.time.LocalDate.now();
                int age = java.time.Period.between(birthDate, today).getYears();

                if (age < 18) {
                    request.setAttribute("error", "Vous devez avoir au moins 18 ans.");
                    User user = userDAO.findById(userId);
                    request.setAttribute("user", user);
                    request.setAttribute("allInterests", interestDAO.findAll());
                    request.setAttribute("userInterestIds", interestDAO.findInterestIdsByUserId(userId));
                    request.getRequestDispatcher("/pages/user/profile.jsp").forward(request, response);
                    return;
                }

                if (age > 99) {
                    request.setAttribute("error", "Veuillez entrer une date de naissance valide.");
                    User user = userDAO.findById(userId);
                    request.setAttribute("user", user);
                    request.setAttribute("allInterests", interestDAO.findAll());
                    request.setAttribute("userInterestIds", interestDAO.findInterestIdsByUserId(userId));
                    request.getRequestDispatcher("/pages/user/profile.jsp").forward(request, response);
                    return;
                }
            } else {
                request.setAttribute("error", "La date de naissance est obligatoire.");
                User user = userDAO.findById(userId);
                request.setAttribute("user", user);
                request.setAttribute("allInterests", interestDAO.findAll());
                request.setAttribute("userInterestIds", interestDAO.findInterestIdsByUserId(userId));
                request.getRequestDispatcher("/pages/user/profile.jsp").forward(request, response);
                return;
            }
        } catch (Exception e) {
            request.setAttribute("error", "Date de naissance invalide.");
            User user = userDAO.findById(userId);
            request.setAttribute("user", user);
            request.setAttribute("allInterests", interestDAO.findAll());
            request.setAttribute("userInterestIds", interestDAO.findInterestIdsByUserId(userId));
            request.getRequestDispatcher("/pages/user/profile.jsp").forward(request, response);
            return;
        }

        User user = userDAO.findById(userId);
        user.setNom(nom);
        user.setGenre(genre);
        user.setDateNaissance(dateNaissance);
        user.setRegion(region);
        user.setVille(ville);

        boolean updated = userDAO.updateProfile(user);
        boolean interestsUpdated = interestDAO.updateUserInterestsWithCustom(userId, interestIds, customInterests);

        if (updated && interestsUpdated) {
            session.setAttribute("userNom", nom);
            request.setAttribute("success", "Profil et centres d'intérêt mis à jour avec succès.");
        } else {
            request.setAttribute("error", "Erreur lors de la mise à jour du profil.");
        }

        request.setAttribute("user", userDAO.findById(userId));
        request.setAttribute("allInterests", interestDAO.findAll());
        request.setAttribute("userInterestIds", interestDAO.findInterestIdsByUserId(userId));
        request.getRequestDispatcher("/pages/user/profile.jsp").forward(request, response);
    }
}
