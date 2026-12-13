package com.fashionstore.controller;

import java.io.IOException;
import java.util.List;

import com.fashionstore.dao.CategoryDAO;
import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.impl.CategoryDAOImpl;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.model.Category;
import com.fashionstore.model.Product;
import com.fashionstore.util.PageUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private final ProductDAO productDAO = new ProductDAOImpl();
    private final CategoryDAO categoryDAO = new CategoryDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Read the filter values from the URL: /products?category=1&q=shirt&sort=price_asc
        int categoryId = parseInt(request.getParameter("category"), 0);

        String keyword = request.getParameter("q");
        keyword = (keyword == null) ? "" : keyword.trim();

        String sort = request.getParameter("sort");
        if (!"price_asc".equals(sort) && !"price_desc".equals(sort)) {
            sort = "newest";
        }

        // Ask the DAO for the matching products
        List<Product> products = productDAO.getProducts(categoryId, keyword, sort);

        Category selectedCategory = (categoryId > 0) ? categoryDAO.getCategoryById(categoryId) : null;

        // Hand everything to the JSP
        PageUtil.loadCommonData(request);
        request.setAttribute("products", products);
        request.setAttribute("selectedCategory", selectedCategory);
        request.setAttribute("selectedCategoryId", categoryId);
        request.setAttribute("keyword", keyword);
        request.setAttribute("sort", sort);

        request.getRequestDispatcher("/WEB-INF/views/products.jsp").forward(request, response);
    }

    // Converts text to a number, or returns a default if it is missing or invalid
    private int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}