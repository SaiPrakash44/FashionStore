package com.fashionstore.util;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.dao.CategoryDAO;
import com.fashionstore.dao.impl.CartDAOImpl;
import com.fashionstore.dao.impl.CategoryDAOImpl;
import com.fashionstore.model.User;

import jakarta.servlet.http.HttpServletRequest;

public class PageUtil {

    private static final CategoryDAO categoryDAO = new CategoryDAOImpl();
    private static final CartDAO cartDAO = new CartDAOImpl();

    // Puts the data needed by the header (navbar) into the request.
    // Call this in every servlet before forwarding to a JSP.
    public static void loadCommonData(HttpServletRequest request) {
        request.setAttribute("categories", categoryDAO.getAllCategories());

        User user = AuthUtil.getLoggedInUser(request);
        int cartCount = (user != null) ? cartDAO.getCartCount(user.getUserId()) : 0;
        request.setAttribute("cartCount", cartCount);
    }
}