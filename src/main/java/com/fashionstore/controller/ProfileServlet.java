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

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    private static final Pattern PHONE_PATTERN = Pattern.compile("^[6-9][0-9]{9}$");

    private final UserDAO userDAO = new UserDAOImpl();

    // Show the profile page
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User user = AuthUtil.requireLogin(request, response);
        if (user == null) {
            return;
        }

        User profile = userDAO.findById(user.getUserId());
        showPage(request, response, profile, null, null);
    }

    // Two forms post here; a hidden field called "action" says which one
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        User user = AuthUtil.requireLogin(request, response);
        if (user == null) {
            return;
        }

        String action = request.getParameter("action");
        if ("details".equals(action)) {
            updateDetails(request, response, user);
        } else if ("password".equals(action)) {
            changePassword(request, response, user);
        } else {
            response.sendRedirect(request.getContextPath() + "/profile");
        }
    }

    // ----- Form 1: name, mobile number and address -----
    private void updateDetails(HttpServletRequest request, HttpServletResponse response, User user)
            throws ServletException, IOException {

        String fullName = trim(request.getParameter("fullName"));
        String phone = trim(request.getParameter("phone"));
        String address = trim(request.getParameter("address"));

        String error = null;
        if (fullName.length() < 2 || fullName.length() > 100) {
            error = "Please enter your full name.";
        } else if (!PHONE_PATTERN.matcher(phone).matches()) {
            error = "Please enter a valid 10-digit mobile number.";
        } else if (address.length() > 255) {
            error = "The address is too long (255 characters at most).";
        }

        User profile = userDAO.findById(user.getUserId());

        // Put what the customer typed into the object, so the form keeps their input
        profile.setFullName(fullName);
        profile.setPhone(phone);
        profile.setAddress(address);

        if (error == null) {
            if (userDAO.updateProfile(profile)) {

                // Refresh the logged-in user, so the navbar shows the new name straight away
                profile.setPassword(null);
                request.getSession().setAttribute("user", profile);

                response.sendRedirect(request.getContextPath() + "/profile?message=saved");
                return;
            }
            error = "Something went wrong while saving. Please try again.";
        }

        profile.setPassword(null);
        showPage(request, response, profile, error, null);
    }

    // ----- Form 2: change password -----
    private void changePassword(HttpServletRequest request, HttpServletResponse response, User user)
            throws ServletException, IOException {

        String current = request.getParameter("currentPassword");
        String newPassword = request.getParameter("newPassword");
        String confirm = request.getParameter("confirmPassword");
        if (current == null) current = "";
        if (newPassword == null) newPassword = "";
        if (confirm == null) confirm = "";

        User profile = userDAO.findById(user.getUserId());   // includes the stored hash

        String error = null;
        if (!PasswordUtil.checkPassword(current, profile.getPassword())) {
            error = "Your current password is not correct.";
        } else if (newPassword.length() < 6 || newPassword.length() > 72) {
            error = "The new password must be 6 to 72 characters long.";
        } else if (!newPassword.equals(confirm)) {
            error = "The two new passwords do not match.";
        } else if (newPassword.equals(current)) {
            error = "The new password must be different from the current one.";
        }

        if (error == null) {
            if (userDAO.updatePassword(user.getUserId(), PasswordUtil.hashPassword(newPassword))) {
                response.sendRedirect(request.getContextPath() + "/profile?message=password");
                return;
            }
            error = "Something went wrong while saving. Please try again.";
        }

        profile.setPassword(null);
        showPage(request, response, profile, null, error);
    }

    private void showPage(HttpServletRequest request, HttpServletResponse response,
                          User profile, String detailsError, String passwordError)
            throws ServletException, IOException {

        profile.setPassword(null);   // the page never needs the hash

        PageUtil.loadCommonData(request);
        request.setAttribute("profile", profile);
        request.setAttribute("detailsError", detailsError);
        request.setAttribute("passwordError", passwordError);

        request.getRequestDispatcher("/WEB-INF/views/profile.jsp").forward(request, response);
    }

    private String trim(String value) {
        return (value == null) ? "" : value.trim();
    }
}