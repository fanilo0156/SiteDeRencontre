package com.rencontre.servlet;

import com.rencontre.dao.UserDAO;
import com.rencontre.model.User;
import com.rencontre.util.PasswordUtil;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nom = request.getParameter("nom");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String genre = request.getParameter("genre");
        String dateNaissanceStr = request.getParameter("date_naissance");
        String region = request.getParameter("region");
        String ville = request.getParameter("ville");

        if (nom == null || nom.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || password == null || password.trim().isEmpty()
                || genre == null || genre.trim().isEmpty()
                || dateNaissanceStr == null || dateNaissanceStr.trim().isEmpty()) {

            request.setAttribute("error", "Veuillez remplir tous les champs obligatoires.");
            request.getRequestDispatcher("/pages/auth/register.jsp").forward(request, response);
            return;
        }

        java.sql.Date dateNaissance = null;

        try {
            dateNaissance = java.sql.Date.valueOf(dateNaissanceStr);

            java.time.LocalDate birthDate = dateNaissance.toLocalDate();
            java.time.LocalDate today = java.time.LocalDate.now();
            int age = java.time.Period.between(birthDate, today).getYears();

            if (age < 18) {
                request.setAttribute("error", "Vous devez avoir au moins 18 ans pour vous inscrire.");
                request.getRequestDispatcher("/pages/auth/register.jsp").forward(request, response);
                return;
            }
        } catch (Exception e) {
            request.setAttribute("error", "Date de naissance invalide.");
            request.getRequestDispatcher("/pages/auth/register.jsp").forward(request, response);
            return;
        }

        if (userDAO.emailExists(email)) {
            request.setAttribute("error", "Cet email est déjà utilisé.");
            request.getRequestDispatcher("/pages/auth/register.jsp").forward(request, response);
            return;
        }

        String hashedPassword = PasswordUtil.hashPassword(password);

        User user = new User(
                nom,
                email,
                hashedPassword,
                genre,
                dateNaissance,
                region,
                ville
        );

        boolean success = userDAO.register(user);

        if (success) {
            response.sendRedirect(request.getContextPath() + "/pages/auth/login.jsp?success=register");
        } else {
            request.setAttribute("error", "Erreur lors de l'inscription. Veuillez réessayer.");
            request.getRequestDispatcher("/pages/auth/register.jsp").forward(request, response);
        }
    }
}