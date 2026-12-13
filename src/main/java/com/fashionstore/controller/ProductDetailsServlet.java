package com.fashionstore.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.model.Product;
import com.fashionstore.util.PageUtil;
import com.fashionstore.util.SizeUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/product")
public class ProductDetailsServlet extends HttpServlet {

    private final ProductDAO productDAO = new ProductDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int productId = parseInt(request.getParameter("id"), 0);
        Product product = productDAO.getProductById(productId);

        if (product == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Product not found");
            return;
        }

        // "You may also like": up to 4 other products from the same category
        List<Product> related = new ArrayList<>();
        for (Product other : productDAO.getProducts(product.getCategoryId(), null, "newest")) {
            if (other.getProductId() != product.getProductId()) {
                related.add(other);
                if (related.size() == 4) {
                    break;
                }
            }
        }

        PageUtil.loadCommonData(request);
        request.setAttribute("product", product);
        request.setAttribute("sizes", SizeUtil.getSizes(product));
        request.setAttribute("relatedProducts", related);

        request.getRequestDispatcher("/WEB-INF/views/product-details.jsp").forward(request, response);
    }

    private int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}