package com.fashionstore.dao;

import java.util.List;

import com.fashionstore.model.Product;

public interface ProductDAO {

    // Home page: products marked as featured
    List<Product> getFeaturedProducts();

    // Home page: most recently added products (limit = how many to return)
    List<Product> getNewArrivals(int limit);

    // Product details page: one product with its category name
    Product getProductById(int productId);

    // Products page: all products, with optional filter, search and sort.
    //   categoryId : 0 means all categories, otherwise only that category
    //   keyword    : null or empty means no search, otherwise match product name
    //   sortBy     : "newest" (default), "price_asc" or "price_desc"
    List<Product> getProducts(int categoryId, String keyword, String sortBy);
}