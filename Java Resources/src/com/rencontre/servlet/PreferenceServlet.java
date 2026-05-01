package com.rencontre.servlet;

import com.rencontre.dao.PreferenceDAO;
import com.rencontre.model.Preference;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/preferences")
public class PreferenceServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private PreferenceDAO preferenceDAO = new PreferenceDAO();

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

        Preference preference = preferenceDAO.findByUserId(userId);
        request.setAttribute("preference", preference);

        request.getRequestDispatcher("/pages/user/preferences.jsp").forward(request, response);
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

        String genreRecherche = request.getParameter("genre_recherche");
        String ageMinStr = request.getParameter("age_min");
        String ageMaxStr = request.getParameter("age_max");
        String regionPreferee = request.getParameter("region_preferee");
        String villePreferee = request.getParameter("ville_preferee");

        int ageMin = 18;
        int ageMax = 99;

        try {
            if (ageMinStr != null && !ageMinStr.trim().isEmpty()) {
                ageMin = Integer.parseInt(ageMinStr);
            }

            if (ageMaxStr != null && !ageMaxStr.trim().isEmpty()) {
                ageMax = Integer.parseInt(ageMaxStr);
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Les âges doivent être des nombres valides.");
            request.setAttribute("preference", preferenceDAO.findByUserId(userId));
            request.getRequestDispatcher("/pages/user/preferences.jsp").forward(request, response);
            return;
        }

        if (genreRecherche == null || genreRecherche.trim().isEmpty()) {
            request.setAttribute("error", "Veuillez choisir le genre recherché.");
            request.setAttribute("preference", preferenceDAO.findByUserId(userId));
            request.getRequestDispatcher("/pages/user/preferences.jsp").forward(request, response);
            return;
        }

        if (ageMin < 18) {
            request.setAttribute("error", "L'âge minimum doit être au moins 18 ans.");
            request.setAttribute("preference", preferenceDAO.findByUserId(userId));
            request.getRequestDispatcher("/pages/user/preferences.jsp").forward(request, response);
            return;
        }

        if (ageMax < ageMin) {
            request.setAttribute("error", "L'âge maximum doit être supérieur ou égal à l'âge minimum.");
            request.setAttribute("preference", preferenceDAO.findByUserId(userId));
            request.getRequestDispatcher("/pages/user/preferences.jsp").forward(request, response);
            return;
        }

        Preference preference = new Preference(
                userId,
                genreRecherche,
                ageMin,
                ageMax,
                regionPreferee,
                villePreferee
        );

        boolean saved = preferenceDAO.saveOrUpdate(preference);

        if (saved) {
            request.setAttribute("success", "Préférences enregistrées avec succès.");
        } else {
            request.setAttribute("error", "Erreur lors de l'enregistrement des préférences.");
        }

        request.setAttribute("preference", preferenceDAO.findByUserId(userId));
        request.getRequestDispatcher("/pages/user/preferences.jsp").forward(request, response);
    }
}