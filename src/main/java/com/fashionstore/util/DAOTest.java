package com.fashionstore.util;

import java.util.List;

import com.fashionstore.dao.CartDAO;
import com.fashionstore.dao.CategoryDAO;
import com.fashionstore.dao.OrderDAO;
import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.UserDAO;
import com.fashionstore.dao.impl.CartDAOImpl;
import com.fashionstore.dao.impl.CategoryDAOImpl;
import com.fashionstore.dao.impl.OrderDAOImpl;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.dao.impl.UserDAOImpl;
import com.fashionstore.model.CartItem;
import com.fashionstore.model.Category;
import com.fashionstore.model.Order;
import com.fashionstore.model.OrderItem;
import com.fashionstore.model.Product;
import com.fashionstore.model.User;

public class DAOTest {

    // false = read-only tests (safe to run any number of times)
    // true  = ALSO tests INSERT / UPDATE / DELETE (changes your data, run it only once)
    private static final boolean RUN_WRITE_TESTS = true;

    public static void main(String[] args) {
        testUserDAO();
        testCategoryDAO();
        testProductDAO();
        testCartDAO();
        testOrderDAO();

        if (RUN_WRITE_TESTS) {
            testWrites();
        }
    }

    // ---------------------------------------------------------------- UserDAO
    private static void testUserDAO() {
        System.out.println("\n===== UserDAO =====");
        UserDAO dao = new UserDAOImpl();

        System.out.println("emailExists(rahul@example.com)  -> " + dao.emailExists("rahul@example.com") + "   (expect true)");
        System.out.println("emailExists(nobody@example.com) -> " + dao.emailExists("nobody@example.com") + "   (expect false)");

        User user = dao.findByEmail("rahul@example.com");
        if (user == null) {
            System.out.println("findByEmail -> NOT FOUND   (expect Rahul Sharma)");
        } else {
            System.out.println("findByEmail -> " + user.getFullName() + " | " + user.getPhone());
            System.out.println("password 'Test@123' matches -> " + PasswordUtil.checkPassword("Test@123", user.getPassword()) + "   (expect true)");
            System.out.println("password 'wrong' matches    -> " + PasswordUtil.checkPassword("wrong", user.getPassword()) + "   (expect false)");
        }

        User byId = dao.findById(2);
        System.out.println("findById(2) -> " + (byId != null ? byId.getFullName() : "NOT FOUND") + "   (expect Priya Nair)");
    }

    // ------------------------------------------------------------ CategoryDAO
    private static void testCategoryDAO() {
        System.out.println("\n===== CategoryDAO =====");
        CategoryDAO dao = new CategoryDAOImpl();

        List<Category> list = dao.getAllCategories();
        System.out.println("getAllCategories -> " + list.size() + " categories   (expect 3)");
        for (Category c : list) {
            System.out.println("   " + c.getCategoryId() + " - " + c.getCategoryName());
        }

        Category c = dao.getCategoryById(2);
        System.out.println("getCategoryById(2) -> " + (c != null ? c.getCategoryName() : "NOT FOUND") + "   (expect Women)");
    }

    // ------------------------------------------------------------- ProductDAO
    private static void testProductDAO() {
        System.out.println("\n===== ProductDAO =====");
        ProductDAO dao = new ProductDAOImpl();

        printProducts("getFeaturedProducts   (expect 8)", dao.getFeaturedProducts());
        printProducts("getNewArrivals(5)     (expect 5)", dao.getNewArrivals(5));

        Product p = dao.getProductById(10);
        System.out.println("\ngetProductById(10) -> " + (p != null
                ? p.getProductName() + " | " + p.getCategoryName() + " | " + p.getPrice()
                : "NOT FOUND") + "   (expect Silk Blend Saree | Women | 2999.0)");

        System.out.println("\n--- filter, search and sort ---");
        printProducts("All products                      (expect 18)", dao.getProducts(0, null, null));
        printProducts("Category Men (1)                  (expect 6)", dao.getProducts(1, null, null));
        printProducts("Search 'jeans'                    (expect 3)", dao.getProducts(0, "jeans", null));
        printProducts("Kids (3), price low to high       (expect 6, ascending)", dao.getProducts(3, null, "price_asc"));
        printProducts("Women (2) + 'kurti', price high   (expect 1)", dao.getProducts(2, "kurti", "price_desc"));
        printProducts("Search 'xyz'                      (expect 0)", dao.getProducts(0, "xyz", null));
    }

    // ---------------------------------------------------------------- CartDAO
    private static void testCartDAO() {
        System.out.println("\n===== CartDAO =====");
        CartDAO dao = new CartDAOImpl();

        List<CartItem> items = dao.getCartItems(1);
        System.out.println("getCartItems(1) -> " + items.size() + " rows   (expect 3)");
        double total = 0;
        for (CartItem i : items) {
            System.out.println("   " + i.getProductName() + " | size " + i.getSize()
                    + " | qty " + i.getQuantity() + " | subtotal " + i.getSubtotal());
            total += i.getSubtotal();
        }
        System.out.println("   cart total = " + total + "   (expect 5996.0)");

        System.out.println("getCartCount(1)  -> " + dao.getCartCount(1) + "   (expect 4)");
        System.out.println("getCartCount(2)  -> " + dao.getCartCount(2) + "   (expect 2)");
        System.out.println("getCartCount(99) -> " + dao.getCartCount(99) + "   (expect 0)");
    }

    // --------------------------------------------------------------- OrderDAO
    private static void testOrderDAO() {
        System.out.println("\n===== OrderDAO =====");
        OrderDAO dao = new OrderDAOImpl();

        List<Order> orders = dao.getOrdersByUser(1);
        System.out.println("getOrdersByUser(1) -> " + orders.size() + " orders   (expect 2, newest first: #3 then #1)");
        for (Order o : orders) {
            System.out.println("   Order #" + o.getOrderId() + " | " + o.getOrderStatus()
                    + " | " + o.getTotalAmount() + " | " + o.getOrderDate());
        }

        Order order = dao.getOrderById(1, 1);
        if (order == null) {
            System.out.println("getOrderById(1, 1) -> NOT FOUND   (expect order #1 with 2 items)");
        } else {
            System.out.println("getOrderById(1, 1) -> order #" + order.getOrderId()
                    + " total " + order.getTotalAmount() + ", " + order.getItems().size() + " items");
            for (OrderItem i : order.getItems()) {
                System.out.println("   " + i.getProductName() + " | size " + i.getSize()
                        + " | qty " + i.getQuantity() + " | price " + i.getPrice());
            }
        }

        // Order #1 belongs to user 1, so user 2 must NOT be able to open it
        System.out.println("getOrderById(1, 2) -> " + dao.getOrderById(1, 2) + "   (expect null)");
    }

    // ------------------------------------------------- write tests (optional)
    private static void testWrites() {
        System.out.println("\n===== WRITE TESTS (data will change) =====");
        UserDAO userDao = new UserDAOImpl();
        CartDAO cartDao = new CartDAOImpl();
        OrderDAO orderDao = new OrderDAOImpl();
        ProductDAO productDao = new ProductDAOImpl();

        // 1. Register a new user
        User nu = new User();
        nu.setFullName("Test User");
        nu.setEmail("test" + System.currentTimeMillis() + "@example.com");
        nu.setPassword(PasswordUtil.hashPassword("Test@123"));
        nu.setPhone("9000000000");
        nu.setAddress("Test Address, Bengaluru");
        System.out.println("registerUser -> " + userDao.registerUser(nu) + "   (expect true)");

        User saved = userDao.findByEmail(nu.getEmail());
        System.out.println("found after register -> " + (saved != null) + "   (expect true)");
        if (saved != null) {
            saved.setPhone("9111111111");
            System.out.println("updateProfile -> " + userDao.updateProfile(saved) + "   (expect true)");
            System.out.println("phone now -> " + userDao.findById(saved.getUserId()).getPhone() + "   (expect 9111111111)");
        }

        // 2. Add the same product + size twice: quantity should add up
        CartItem item = new CartItem();
        item.setUserId(2);
        item.setProductId(11);
        item.setSize("M");
        item.setQuantity(1);
        cartDao.addToCart(item);
        cartDao.addToCart(item);

        int cartId = 0;
        for (CartItem i : cartDao.getCartItems(2)) {
            if (i.getProductId() == 11 && "M".equals(i.getSize())) {
                cartId = i.getCartId();
                System.out.println("addToCart twice -> qty " + i.getQuantity() + "   (expect 2)");
            }
        }

        // 3. Update quantity, then try removing as the wrong user and the right user
        System.out.println("updateQuantity -> " + cartDao.updateQuantity(cartId, 2, 5) + "   (expect true)");
        System.out.println("removeItem as wrong user (1) -> " + cartDao.removeItem(cartId, 1) + "   (expect false)");
        System.out.println("removeItem as right user (2) -> " + cartDao.removeItem(cartId, 2) + "   (expect true)");

        // 4. Place an order for user 3 from his cart (Amit has 2 cart rows)
        List<CartItem> cart = cartDao.getCartItems(3);
        System.out.println("\nAmit's cart rows before order -> " + cart.size() + "   (expect 2)");

        Order order = new Order();
        order.setUserId(3);
        order.setDeliveryAddress("8, Indiranagar, Bengaluru, Karnataka 560038");
        order.setPaymentMethod("COD");

        int orderId = orderDao.placeOrder(order, cart);
        System.out.println("placeOrder -> order id " + orderId + "   (expect 5)");

        Order placed = orderDao.getOrderById(orderId, 3);
        if (placed != null) {
            System.out.println("saved order total " + placed.getTotalAmount() + ", items " + placed.getItems().size()
                    + ", status " + placed.getOrderStatus() + "   (expect 1497.0 / 2 / Placed)");
        }
        System.out.println("cart count after order -> " + cartDao.getCartCount(3) + "   (expect 0)");
        System.out.println("stock of product 13 -> " + productDao.getProductById(13).getStock() + "   (expect 68)");
        System.out.println("stock of product 14 -> " + productDao.getProductById(14).getStock() + "   (expect 54)");
    }

    // ----------------------------------------------------------------- helper
    private static void printProducts(String title, List<Product> list) {
        System.out.println("\n" + title + " -> " + list.size() + " found");
        for (Product p : list) {
            System.out.println("   " + p.getProductId() + " | " + p.getProductName()
                    + " | " + p.getCategoryName() + " | " + p.getPrice());
        }
    }
}