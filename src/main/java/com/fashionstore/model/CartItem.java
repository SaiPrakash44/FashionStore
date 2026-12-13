package com.fashionstore.model;

public class CartItem {

    private int cartId;
    private int userId;
    private int productId;
    private String size;
    private int quantity;

    // Extra fields (from products table) so the Cart page can show product details
    private String productName;
    private double price;
    private String imageUrl;

    public CartItem() {
    }

    public int getCartId() { return cartId; }
    public void setCartId(int cartId) { this.cartId = cartId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    // Calculated value, not stored in the database
    public double getSubtotal() { return price * quantity; }
}