package com.fashionstore.util;

import java.util.List;

import com.fashionstore.model.Product;

public class SizeUtil {

    // The size options for a product, based on what kind of product it is
    public static List<String> getSizes(Product product) {
        String name = product.getProductName().toLowerCase();
        String category = product.getCategoryName();

        if ("Kids".equalsIgnoreCase(category)) {
            return List.of("2-3Y", "4-5Y", "6-7Y", "8-9Y");
        }
        if (name.contains("saree")) {
            return List.of("Free");
        }
        if (name.contains("jeans") || name.contains("trousers")) {
            if ("Women".equalsIgnoreCase(category)) {
                return List.of("28", "30", "32", "34");
            }
            return List.of("30", "32", "34", "36");
        }
        return List.of("S", "M", "L", "XL");
    }
}