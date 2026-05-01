package com.rencontre.servlet;

import com.rencontre.dao.UserDAO;
import com.rencontre.model.User;
import com.rencontre.util.PasswordUtil;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || email.trim().isEmpty()
                || password == null || password.trim().isEmpty()) {

            request.setAttribute("error", "Veuillez remplir l'email et le mot de passe.");
            request.getRequestDispatcher("/pages/auth/login.jsp").forward(request, response);
            return;
        }

        String hashedPassword = PasswordUtil.hashPassword(password);

        User user = userDAO.login(email, hashedPassword);

        if (user != null) {
            HttpSession session = request.getSession();

            session.setAttribute("userId", user.getId());
            session.setAttribute("userNom", user.getNom());
            session.setAttribute("userEmail", user.getEmail());
            session.setAttribute("userStatut", user.getStatut());

            response.sendRedirect(request.getContextPath() + "/pages/user/dashboard.jsp");
        } else {
            request.setAttribute("error", "Email ou mot de passe incorrect.");
            request.getRequestDispatcher("/pages/auth/login.jsp").forward(request, response);
        }
    }
}

