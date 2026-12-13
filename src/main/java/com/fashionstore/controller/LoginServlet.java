package com.fashionstore.controller;

import java.io.IOException;

import com.fashionstore.dao.UserDAO;
import com.fashionstore.dao.impl.UserDAOImpl;
import com.fashionstore.model.User;
import com.fashionstore.util.AuthUtil;
import com.fashionstore.util.PageUtil;
import com.fashionstore.util.PasswordUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAOImpl();

    // Show the login form
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (AuthUtil.getLoggedInUser(request) != null) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }
        showForm(request, response);
    }

    // Check the email and password
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");
        email = (email == null) ? "" : email.trim().toLowerCase();
        if (password == null) password = "";

        User user = userDAO.findByEmail(email);

        // Same message for "no such email" and "wrong password", so nobody can find out which emails exist
        if (user == null || !PasswordUtil.checkPassword(password, user.getPassword())) {
            request.setAttribute("error", "Invalid email or password.");
            request.setAttribute("email", email);
            showForm(request, response);
            return;
        }

        // Login succeeded: start a session with a fresh session id
        HttpSession session = request.getSession(true);
        request.changeSessionId();

        user.setPassword(null);               // the hash is not needed after this point
        session.setAttribute("user", user);

        // Go back to the page the customer wanted before being asked to log in
        String target = (String) session.getAttribute("redirectAfterLogin");
        session.removeAttribute("redirectAfterLogin");

        String contextPath = request.getContextPath();
        if (target != null && target.startsWith(contextPath + "/")) {
            response.sendRedirect(target);
        } else {
            response.sendRedirect(contextPath + "/home");
        }
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PageUtil.loadCommonData(request);
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }
}