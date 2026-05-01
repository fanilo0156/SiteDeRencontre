package com.rencontre.servlet;

import com.rencontre.dao.UserDAO;
import com.rencontre.dao.InterestDAO;
import com.rencontre.model.User;
import com.rencontre.model.Interest;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/view-profile")
public class ViewProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private UserDAO userDAO = new UserDAO();
    private InterestDAO interestDAO = new InterestDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(request.getContextPath() + "/pages/auth/login.jsp");
            return;
        }

        String idStr = request.getParameter("id");

        if (idStr == null || idStr.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/matches");
            return;
        }

        int candidateId = Integer.parseInt(idStr);
        User candidate = userDAO.findById(candidateId);

        if (candidate == null) {
            response.sendRedirect(request.getContextPath() + "/matches");
            return;
        }

        List<Interest> allInterests = interestDAO.findAll();
        List<Integer> candidateInterestIds = interestDAO.findInterestIdsByUserId(candidateId);

        request.setAttribute("candidate", candidate);
        request.setAttribute("allInterests", allInterests);
        request.setAttribute("candidateInterestIds", candidateInterestIds);

        request.getRequestDispatcher("/pages/user/view-profile.jsp").forward(request, response);
    }
}
