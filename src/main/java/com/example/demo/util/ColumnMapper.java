package com.example.demo.util;

import com.example.demo.entity.Product;
import org.springframework.jdbc.core.RowMapper;

public class ColumnMapper {
    public static final RowMapper<Product> productRowMapper = (rs, rowNum) -> {
        Product product = new Product();
        product.setId(rs.getLong("id"));
        product.setName(rs.getString("name"));
        product.setPrice(rs.getBigDecimal("price"));
        return product;
    };
}
