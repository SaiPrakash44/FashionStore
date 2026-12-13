package com.fashionstore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore.dao.ProductDAO;
import com.fashionstore.model.Product;
import com.fashionstore.util.DBConnection;

public class ProductDAOImpl implements ProductDAO {

    // Common part of every product query: joins categories to get the category name
    private static final String BASE_SELECT =
            "SELECT p.product_id, p.category_id, p.product_name, p.description, p.price, "
          + "p.image_url, p.stock, p.is_featured, p.created_at, c.category_name "
          + "FROM products p JOIN categories c ON p.category_id = c.category_id";

    @Override
    public List<Product> getFeaturedProducts() {
        List<Product> list = new ArrayList<>();
        String sql = BASE_SELECT + " WHERE p.is_featured = TRUE ORDER BY p.product_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapProduct(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Product> getNewArrivals(int limit) {
        List<Product> list = new ArrayList<>();
        String sql = BASE_SELECT + " ORDER BY p.created_at DESC, p.product_id DESC LIMIT ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, limit);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapProduct(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Product getProductById(int productId) {
        String sql = BASE_SELECT + " WHERE p.product_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapProduct(rs);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Product> getProducts(int categoryId, String keyword, String sortBy) {
        List<Product> list = new ArrayList<>();

        // Build the query step by step, adding only the conditions that are needed
        StringBuilder sql = new StringBuilder(BASE_SELECT + " WHERE 1 = 1");
        List<Object> params = new ArrayList<>();

        if (categoryId > 0) {
            sql.append(" AND p.category_id = ?");
            params.add(categoryId);
        }

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND p.product_name LIKE ?");
            params.add("%" + keyword.trim() + "%");
        }

        // Sorting: only fixed, known values are ever added to the SQL text
        if ("price_asc".equals(sortBy)) {
            sql.append(" ORDER BY p.price ASC");
        } else if ("price_desc".equals(sortBy)) {
            sql.append(" ORDER BY p.price DESC");
        } else {
            sql.append(" ORDER BY p.created_at DESC, p.product_id DESC");
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapProduct(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private Product mapProduct(ResultSet rs) throws SQLException {
        Product p = new Product();
        p.setProductId(rs.getInt("product_id"));
        p.setCategoryId(rs.getInt("category_id"));
        p.setProductName(rs.getString("product_name"));
        p.setDescription(rs.getString("description"));
        p.setPrice(rs.getDouble("price"));
        p.setImageUrl(rs.getString("image_url"));
        p.setStock(rs.getInt("stock"));
        p.setFeatured(rs.getBoolean("is_featured"));
        p.setCreatedAt(rs.getTimestamp("created_at"));
        p.setCategoryName(rs.getString("category_name"));
        return p;
    }
}