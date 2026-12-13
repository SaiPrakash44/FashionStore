package com.fashionstore.controller;

import java.io.IOException;
import java.util.List;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.dao.OrderDAO;
import com.fashionstore.dao.UserDAO;
import com.fashionstore.dao.impl.CartDAOImpl;
import com.fashionstore.dao.impl.OrderDAOImpl;
import com.fashionstore.dao.impl.UserDAOImpl;
import com.fashionstore.model.CartItem;
import com.fashionstore.model.Order;
import com.fashionstore.model.User;
import com.fashionstore.util.AuthUtil;
import com.fashionstore.util.PageUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet({"/checkout", "/order-success"})
public class CheckoutServlet extends HttpServlet {

    private final CartDAO cartDAO = new CartDAOImpl();
    private final OrderDAO orderDAO = new OrderDAOImpl();
    private final UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User user = AuthUtil.requireLogin(request, response);
        if (user == null) {
            return;
        }

        // The same servlet serves two URLs; getServletPath() tells us which one was asked for
        if ("/order-success".equals(request.getServletPath())) {
            showSuccess(request, response, user);
        } else {
            showCheckout(request, response, user, null, null);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        User user = AuthUtil.requireLogin(request, response);
        if (user == null) {
            return;
        }

        String contextPath = request.getContextPath();

        if (!"/checkout".equals(request.getServletPath())) {
            response.sendRedirect(contextPath + "/home");
            return;
        }

        List<CartItem> items = cartDAO.getCartItems(user.getUserId());
        if (items.isEmpty()) {
            response.sendRedirect(contextPath + "/cart");
            return;
        }

        String address = request.getParameter("deliveryAddress");
        address = (address == null) ? "" : address.trim();

        if (address.length() < 10 || address.length() > 255) {
            showCheckout(request, response, user, address,
                    "Please enter a complete delivery address (10 to 255 characters).");
            return;
        }

        Order order = new Order();
        order.setUserId(user.getUserId());
        order.setDeliveryAddress(address);
        order.setPaymentMethod("COD");   // Cash on Delivery is the only payment method for now

        // Saves the order and its items, reduces stock and empties the cart, all in one transaction
        int orderId = orderDAO.placeOrder(order, items);

        if (orderId == 0) {
            showCheckout(request, response, user, address,
                    "We could not place your order. An item may have just gone out of stock. "
                    + "Please review your bag and try again.");
            return;
        }

        // Redirect, so refreshing the confirmation page can't place the order again
        response.sendRedirect(contextPath + "/order-success?id=" + orderId);
    }

    private void showCheckout(HttpServletRequest request, HttpServletResponse response,
                              User user, String address, String error)
            throws ServletException, IOException {

        List<CartItem> items = cartDAO.getCartItems(user.getUserId());
        if (items.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        // Load fresh details, so the saved address in the profile can be offered
        User current = userDAO.findById(user.getUserId());
        if (current == null) {
            current = user;
        }
        if (address == null) {
            address = (current.getAddress() != null) ? current.getAddress() : "";
        }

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
        request.setAttribute("customer", current);
        request.setAttribute("deliveryAddress", address);
        request.setAttribute("error", error);

        request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
    }

    private void showSuccess(HttpServletRequest request, HttpServletResponse response, User user)
            throws ServletException, IOException {

        int orderId = parseInt(request.getParameter("id"), 0);

        // The user id is part of the query, so customers can only open their own orders
        Order order = orderDAO.getOrderById(orderId, user.getUserId());
        if (order == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Order not found");
            return;
        }

        PageUtil.loadCommonData(request);
        request.setAttribute("order", order);
        request.getRequestDispatcher("/WEB-INF/views/order-success.jsp").forward(request, response);
    }

    private int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}