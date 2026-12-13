package com.fashionstore.dao;

import java.util.List;

import com.fashionstore.model.CartItem;

public interface CartDAO {

    // Product details page: add to cart.
    // If the same product and size is already in the cart, increase its quantity.
    boolean addToCart(CartItem item);

    // Cart and Checkout pages: all items in a user's cart, with product details
    List<CartItem> getCartItems(int userId);

    // Cart page: change the quantity of one cart row
    boolean updateQuantity(int cartId, int userId, int quantity);

    // Cart page: remove one row from the cart
    boolean removeItem(int cartId, int userId);

    // Remove everything from a user's cart
    boolean clearCart(int userId);

    // Navbar: number shown on the cart icon
    int getCartCount(int userId);
}