package com.example.demo.repository;

import com.example.demo.entity.Product;
import com.example.demo.util.ColumnMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ProductRepository {
    private final JdbcTemplate jdbcTemplate;

    public Product save(Product product) {

        String sql = "INSERT INTO products(name, price) VALUES (?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps =
                    connection.prepareStatement(
                            sql,
                            Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, product.getName());
            ps.setBigDecimal(2, product.getPrice());

            return ps;
        }, keyHolder);

        product.setId(keyHolder.getKey().longValue());

        return product;
    }

    public Optional<Product> findById(Long id) {
        String sql = "SELECT id, name, price FROM products WHERE id = ?";

        try {
            Product product =
                    jdbcTemplate.queryForObject(
                            sql,
                            ColumnMapper.productRowMapper,
                            id);

            return Optional.of(product);

        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    public List<Product> findAll() {
        String sql = "SELECT id, name, price FROM products ORDER BY id";

        return jdbcTemplate.query(
                sql,
                ColumnMapper.productRowMapper);
    }

}
