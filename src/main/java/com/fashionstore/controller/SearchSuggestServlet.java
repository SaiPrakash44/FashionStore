package com.fashionstore.controller;

import java.io.IOException;
import java.util.List;

import com.fashionstore.dao.ProductDAO;
import com.fashionstore.dao.impl.ProductDAOImpl;
import com.fashionstore.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/search-suggest")
public class SearchSuggestServlet extends HttpServlet {

    private static final int MAX_SUGGESTIONS = 6;

    private final ProductDAO productDAO = new ProductDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String query = request.getParameter("q");
        query = (query == null) ? "" : query.trim();
        if (query.length() > 50) {
            query = query.substring(0, 50);
        }

        // Too short to be useful: send an empty list
        if (query.length() < 2) {
            response.getWriter().write("[]");
            return;
        }

        // The same search the Products page uses
        List<Product> found = productDAO.getProducts(0, query, "newest");

        // Build the JSON by hand: [ {"id":1,"name":"...","category":"...","price":999.0,"image":"..."}, ... ]
        StringBuilder json = new StringBuilder("[");
        int count = 0;
        for (Product p : found) {
            if (count == MAX_SUGGESTIONS) {
                break;
            }
            if (count > 0) {
                json.append(',');
            }
            json.append("{\"id\":").append(p.getProductId())
                .append(",\"name\":\"").append(escape(p.getProductName()))
                .append("\",\"category\":\"").append(escape(p.getCategoryName()))
                .append("\",\"price\":").append(p.getPrice())
                .append(",\"image\":\"").append(escape(p.getImageUrl() == null ? "" : p.getImageUrl()))
                .append("\"}");
            count++;
        }
        json.append(']');

        response.getWriter().write(json.toString());
    }

    // Makes text safe to place inside a JSON string
    private String escape(String text) {
        StringBuilder out = new StringBuilder();
        for (char c : text.toCharArray()) {
            switch (c) {
                case '"':  out.append("\\\""); break;
                case '\\': out.append("\\\\"); break;
                case '\n': out.append("\\n");  break;
                case '\r': out.append("\\r");  break;
                case '\t': out.append("\\t");  break;
                default:
                    if (c < 0x20) {
                        out.append(String.format("\\u%04x", (int) c));
                    } else {
                        out.append(c);
                    }
            }
        }
        return out.toString();
    }
}