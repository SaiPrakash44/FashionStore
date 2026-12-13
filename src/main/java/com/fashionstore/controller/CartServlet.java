package com.fashionstore.controller;

import java.io.IOException;
import java.util.List;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.impl.CartDAOImpl;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.model.CartItem;
import com.fashionstore.model.Product;
import com.fashionstore.model.User;
import com.fashionstore.util.AuthUtil;
import com.fashionstore.util.PageUtil;
import com.fashionstore.util.SizeUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private static final int MAX_QTY = 10;   // most of one item a customer can hold

    private final CartDAO cartDAO = new CartDAOImpl();
    private final ProductDAO productDAO = new ProductDAOImpl();

    // Show the cart page
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User user = AuthUtil.requireLogin(request, response);
        if (user == null) {
            return;
        }

        List<CartItem> items = cartDAO.getCartItems(user.getUserId());

        double total = 0;
        int totalQuantity = 0;
        for (CartItem item : items) {
            total += item.getSubtotal();
            totalQuantity += item.getQuantity();
        }

        PageUtil.loadCommonData(request);
        request.setAttribute("cartItems", items);
        request.setAttribute("cartTotal", total);
        request.setAttribute("totalQuantity", totalQuantity);

        request.getRequestDispatcher("/WEB-INF/views/cart.jsp").forward(request, response);
    }

    // Add, update or remove an item (the form says which, in a hidden field called "action")
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        if (action == null) {
            action = "";
        }
        String contextPath = request.getContextPath();

        // JavaScript (fetch) adds this header, so we know to answer with JSON instead of a redirect
        boolean ajax = "fetch".equals(request.getHeader("X-Requested-With"));

        User user = AuthUtil.getLoggedInUser(request);
        if (user == null) {
            // Not logged in: after login, bring the customer back to the product they were viewing
            int productId = parseInt(request.getParameter("productId"), 0);
            if ("add".equals(action) && productId > 0) {
                request.getSession(true).setAttribute("redirectAfterLogin", contextPath + "/product?id=" + productId);
            }

            if (ajax) {
                sendJson(response, HttpServletResponse.SC_UNAUTHORIZED,
                        "{\"ok\":false,\"login\":true,\"redirect\":\"" + contextPath + "/login\"}");
                return;
            }
            response.sendRedirect(contextPath + "/login");
            return;
        }

        String message = "";
        if ("add".equals(action)) {
            message = addItem(request, user);
        } else if ("update".equals(action)) {
            message = updateItem(request, user);
        } else if ("remove".equals(action)) {
            message = removeItem(request, user);
        }

        // AJAX request: answer with a small piece of JSON
        if (ajax) {
            boolean ok = "added".equals(message) || "stock".equals(message);
            int count = cartDAO.getCartCount(user.getUserId());
            sendJson(response, HttpServletResponse.SC_OK,
                    "{\"ok\":" + ok + ",\"message\":\"" + messageText(message) + "\",\"cartCount\":" + count + "}");
            return;
        }

        // Normal form: redirect (not forward), so refreshing the page can't repeat the action
        response.sendRedirect(contextPath + "/cart" + (message.isEmpty() ? "" : "?message=" + message));
    }

    private String addItem(HttpServletRequest request, User user) {
        int productId = parseInt(request.getParameter("productId"), 0);
        String size = request.getParameter("size");
        int quantity = Math.max(1, parseInt(request.getParameter("quantity"), 1));

        Product product = productDAO.getProductById(productId);
        if (product == null || size == null || product.getStock() <= 0
                || !SizeUtil.getSizes(product).contains(size)) {
            return "invalid";
        }

        int allowed = Math.min(product.getStock(), MAX_QTY);

        // How many of this product and size are already in the bag?
        int existing = 0;
        for (CartItem item : cartDAO.getCartItems(user.getUserId())) {
            if (item.getProductId() == productId && item.getSize().equals(size)) {
                existing = item.getQuantity();
            }
        }

        int canAdd = allowed - existing;
        if (canAdd <= 0) {
            return "limit";
        }

        String message = "added";
        if (quantity > canAdd) {
            quantity = canAdd;
            message = "stock";
        }

        CartItem item = new CartItem();
        item.setUserId(user.getUserId());
        item.setProductId(productId);
        item.setSize(size);
        item.setQuantity(quantity);

        return cartDAO.addToCart(item) ? message : "invalid";
    }

    private String updateItem(HttpServletRequest request, User user) {
        int cartId = parseInt(request.getParameter("cartId"), 0);
        int quantity = parseInt(request.getParameter("quantity"), 1);

        if (quantity < 1) {
            cartDAO.removeItem(cartId, user.getUserId());
            return "removed";
        }

        // Find the cart row, to know which product it is
        CartItem row = null;
        for (CartItem item : cartDAO.getCartItems(user.getUserId())) {
            if (item.getCartId() == cartId) {
                row = item;
            }
        }
        if (row == null) {
            return "invalid";
        }

        Product product = productDAO.getProductById(row.getProductId());
        int allowed = (product == null) ? 0 : Math.min(product.getStock(), MAX_QTY);
        if (allowed < 1) {
            return "limit";
        }

        String message = "";
        if (quantity > allowed) {
            quantity = allowed;
            message = "stock";
        }

        cartDAO.updateQuantity(cartId, user.getUserId(), quantity);
        return message;
    }

    private String removeItem(HttpServletRequest request, User user) {
        int cartId = parseInt(request.getParameter("cartId"), 0);
        cartDAO.removeItem(cartId, user.getUserId());
        return "removed";
    }

    // Text shown in the pop-up for each result code (no quotes inside, so it is safe inside JSON)
    private String messageText(String code) {
        switch (code) {
            case "added":
                return "Added to your bag";
            case "stock":
                return "Added the maximum quantity available";
            case "limit":
                return "You already have the maximum quantity of this item";
            default:
                return "Could not add this item. Please choose a size and try again";
        }
    }

    private void sendJson(HttpServletResponse response, int status, String json) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
    }

    private int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}