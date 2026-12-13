package com.fashionstore.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.OrderDAO;
import com.fashionstore.dao.impl.OrderDAOImpl;
import com.fashionstore.model.Order;
import com.fashionstore.model.User;
import com.fashionstore.util.AuthUtil;
import com.fashionstore.util.PageUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet({"/orders", "/order"})
public class OrderServlet extends HttpServlet {

    private final OrderDAO orderDAO = new OrderDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User user = AuthUtil.requireLogin(request, response);
        if (user == null) {
            return;
        }

        if ("/order".equals(request.getServletPath())) {
            showDetails(request, response, user);
        } else {
            showList(request, response, user);
        }
    }

    // /orders : all of the customer's orders, each with its items
    private void showList(HttpServletRequest request, HttpServletResponse response, User user)
            throws ServletException, IOException {

        List<Order> orders = new ArrayList<>();

        // getOrdersByUser() returns the orders only, so we load each order's items one by one.
        // (A larger shop would fetch everything in one query, but this is fine for a few orders.)
        for (Order summary : orderDAO.getOrdersByUser(user.getUserId())) {
            Order full = orderDAO.getOrderById(summary.getOrderId(), user.getUserId());
            orders.add(full != null ? full : summary);
        }

        PageUtil.loadCommonData(request);
        request.setAttribute("orders", orders);
        request.getRequestDispatcher("/WEB-INF/views/my-orders.jsp").forward(request, response);
    }

    // /order?id=5 : one order in full
    private void showDetails(HttpServletRequest request, HttpServletResponse response, User user)
            throws ServletException, IOException {

        int orderId = parseInt(request.getParameter("id"), 0);

        // The user id is part of the query, so a customer can never open someone else's order
        Order order = orderDAO.getOrderById(orderId, user.getUserId());
        if (order == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Order not found");
            return;
        }

        PageUtil.loadCommonData(request);
        request.setAttribute("order", order);
        request.getRequestDispatcher("/WEB-INF/views/order-details.jsp").forward(request, response);
    }

    private int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}