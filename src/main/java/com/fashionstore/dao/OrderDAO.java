package com.fashionstore.dao;

import java.util.List;

import com.fashionstore.model.CartItem;
import com.fashionstore.model.Order;

public interface OrderDAO {

    // Checkout page: place an order from the cart items.
    // In one transaction it will: save the order, save its items,
    // reduce product stock, and clear the user's cart.
    // Returns the new order id, or 0 if it failed.
    int placeOrder(Order order, List<CartItem> cartItems);

    // My orders page: all orders of a user, newest first
    List<Order> getOrdersByUser(int userId);

    // Order success and Order details pages: one order with its items.
    // userId makes sure customers can only open their own orders.
    Order getOrderById(int orderId, int userId);
}