package com.fashionstore.controller;

import java.io.IOException;
import java.util.regex.Pattern;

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

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^[6-9][0-9]{9}$");

    private final UserDAO userDAO = new UserDAOImpl();

    // Show the empty form
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (AuthUtil.getLoggedInUser(request) != null) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }
        showForm(request, response);
    }

    // Handle the submitted form
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String fullName = trim(request.getParameter("fullName"));
        String email = trim(request.getParameter("email")).toLowerCase();
        String phone = trim(request.getParameter("phone"));
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        if (password == null) password = "";
        if (confirmPassword == null) confirmPassword = "";

        // Validate (the browser checks too, but the server must never trust the browser)
        String error = null;
        if (fullName.length() < 2 || fullName.length() > 100) {
            error = "Please enter your full name.";
        } else if (!EMAIL_PATTERN.matcher(email).matches() || email.length() > 100) {
            error = "Please enter a valid email address.";
        } else if (!PHONE_PATTERN.matcher(phone).matches()) {
            error = "Please enter a valid 10-digit mobile number.";
        } else if (password.length() < 6 || password.length() > 72) {
            error = "Password must be 6 to 72 characters long.";
        } else if (!password.equals(confirmPassword)) {
            error = "The two passwords do not match.";
        } else if (userDAO.emailExists(email)) {
            error = "This email is already registered. Please log in instead.";
        }

        if (error == null) {
            User user = new User();
            user.setFullName(fullName);
            user.setEmail(email);
            user.setPhone(phone);
            user.setPassword(PasswordUtil.hashPassword(password));   // never store the plain password

            if (userDAO.registerUser(user)) {
                response.sendRedirect(request.getContextPath() + "/login?registered=true");
                return;
            }
            error = "Something went wrong while creating your account. Please try again.";
        }

        // Show the form again with the message, keeping what the customer typed
        request.setAttribute("error", error);
        request.setAttribute("fullName", fullName);
        request.setAttribute("email", email);
        request.setAttribute("phone", phone);
        showForm(request, response);
    }

    private void showForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PageUtil.loadCommonData(request);
        request.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(request, response);
    }

    private String trim(String value) {
        return (value == null) ? "" : value.trim();
    }
}