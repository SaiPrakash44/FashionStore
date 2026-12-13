package com.fashionstore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.OrderDAO;
import com.fashionstore.model.CartItem;
import com.fashionstore.model.Order;
import com.fashionstore.model.OrderItem;
import com.fashionstore.util.DBConnection;

public class OrderDAOImpl implements OrderDAO {

    @Override
    public int placeOrder(Order order, List<CartItem> cartItems) {
        if (cartItems == null || cartItems.isEmpty()) {
            return 0;
        }

        String insertOrder = "INSERT INTO orders (user_id, total_amount, delivery_address, payment_method) "
                           + "VALUES (?, ?, ?, ?)";
        String insertItem = "INSERT INTO order_items (order_id, product_id, size, quantity, price) "
                          + "VALUES (?, ?, ?, ?, ?)";
        String reduceStock = "UPDATE products SET stock = stock - ? WHERE product_id = ? AND stock >= ?";
        String clearCart = "DELETE FROM cart_items WHERE user_id = ?";

        // The total is calculated here from the cart, not trusted from the form
        double total = 0;
        for (CartItem item : cartItems) {
            total += item.getSubtotal();
        }

        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);   // start the transaction

            // 1. Save the order and get its generated id
            int orderId;
            try (PreparedStatement ps = con.prepareStatement(insertOrder, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, order.getUserId());
                ps.setDouble(2, total);
                ps.setString(3, order.getDeliveryAddress());
                ps.setString(4, order.getPaymentMethod());
                ps.executeUpdate();

                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (!keys.next()) {
                        throw new SQLException("Order id was not generated");
                    }
                    orderId = keys.getInt(1);
                }
            }

            // 2. Save each item and reduce its stock
            try (PreparedStatement itemPs = con.prepareStatement(insertItem);
                 PreparedStatement stockPs = con.prepareStatement(reduceStock)) {

                for (CartItem item : cartItems) {
                    itemPs.setInt(1, orderId);
                    itemPs.setInt(2, item.getProductId());
                    itemPs.setString(3, item.getSize());
                    itemPs.setInt(4, item.getQuantity());
                    itemPs.setDouble(5, item.getPrice());
                    itemPs.executeUpdate();

                    stockPs.setInt(1, item.getQuantity());
                    stockPs.setInt(2, item.getProductId());
                    stockPs.setInt(3, item.getQuantity());
                    if (stockPs.executeUpdate() == 0) {
                        throw new SQLException("Not enough stock for product " + item.getProductId());
                    }
                }
            }

            // 3. Empty the user's cart
            try (PreparedStatement ps = con.prepareStatement(clearCart)) {
                ps.setInt(1, order.getUserId());
                ps.executeUpdate();
            }

            con.commit();   // everything succeeded: save permanently
            order.setOrderId(orderId);
            order.setTotalAmount(total);
            return orderId;

        } catch (SQLException e) {
            e.printStackTrace();
            if (con != null) {
                try {
                    con.rollback();   // something failed: undo everything
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            return 0;

        } finally {
            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @Override
    public List<Order> getOrdersByUser(int userId) {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT * FROM orders WHERE user_id = ? ORDER BY order_date DESC, order_id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapOrder(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Order getOrderById(int orderId, int userId) {
        String orderSql = "SELECT * FROM orders WHERE order_id = ? AND user_id = ?";
        String itemsSql = "SELECT oi.order_item_id, oi.order_id, oi.product_id, oi.size, oi.quantity, oi.price, "
                        + "p.product_name, p.image_url "
                        + "FROM order_items oi JOIN products p ON oi.product_id = p.product_id "
                        + "WHERE oi.order_id = ? ORDER BY oi.order_item_id";

        try (Connection con = DBConnection.getConnection()) {

            Order order = null;
            try (PreparedStatement ps = con.prepareStatement(orderSql)) {
                ps.setInt(1, orderId);
                ps.setInt(2, userId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        order = mapOrder(rs);
                    }
                }
            }

            if (order == null) {
                return null;   // not found, or it belongs to another user
            }

            try (PreparedStatement ps = con.prepareStatement(itemsSql)) {
                ps.setInt(1, orderId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        OrderItem item = new OrderItem();
                        item.setOrderItemId(rs.getInt("order_item_id"));
                        item.setOrderId(rs.getInt("order_id"));
                        item.setProductId(rs.getInt("product_id"));
                        item.setSize(rs.getString("size"));
                        item.setQuantity(rs.getInt("quantity"));
                        item.setPrice(rs.getDouble("price"));
                        item.setProductName(rs.getString("product_name"));
                        item.setImageUrl(rs.getString("image_url"));
                        order.getItems().add(item);
                    }
                }
            }

            return order;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private Order mapOrder(ResultSet rs) throws SQLException {
        Order order = new Order();
        order.setOrderId(rs.getInt("order_id"));
        order.setUserId(rs.getInt("user_id"));
        order.setTotalAmount(rs.getDouble("total_amount"));
        order.setDeliveryAddress(rs.getString("delivery_address"));
        order.setPaymentMethod(rs.getString("payment_method"));
        order.setOrderStatus(rs.getString("order_status"));
        order.setOrderDate(rs.getTimestamp("order_date"));
        return order;
    }
}