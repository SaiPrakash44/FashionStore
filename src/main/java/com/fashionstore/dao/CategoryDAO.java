package com.fashionstore.dao;

import java.util.List;

import com.fashionstore.model.Category;

public interface CategoryDAO {

    // Navbar and Products page: list all categories for the filter
    List<Category> getAllCategories();

    // Get one category (for example, to show its name as a page heading)
    Category getCategoryById(int categoryId);
}