package com.fashionstore.util;

import java.io.IOException;

import com.fashionstore.model.User;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AuthUtil {

    // Returns the logged-in user, or null if nobody is logged in
    public static User getLoggedInUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return null;
        }
        return (User) session.getAttribute("user");
    }

    // For protected pages: returns the user, or redirects to the login page and returns null.
    // Usage in a servlet:
    //     User user = AuthUtil.requireLogin(request, response);
    //     if (user == null) return;
    public static User requireLogin(HttpServletRequest request, HttpServletResponse response) throws IOException {
        User user = getLoggedInUser(request);
        if (user == null) {

            // Remember the page, so the customer comes back to it after logging in
            // (only for GET requests, because a form submission can't be replayed)
            if ("GET".equalsIgnoreCase(request.getMethod())) {
                String target = request.getRequestURI();
                if (request.getQueryString() != null) {
                    target += "?" + request.getQueryString();
                }
                request.getSession(true).setAttribute("redirectAfterLogin", target);
            }

            response.sendRedirect(request.getContextPath() + "/login");
        }
        return user;
    }
}