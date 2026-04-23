package com.restaurant.ex4.repository;

import com.restaurant.ex4.entity.Stock;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StockRepository {
    private final JdbcTemplate jdbcTemplate;

    public StockRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Stock findById(Long id) {
        return jdbcTemplate.queryForObject(
                "SELECT * FROM stock WHERE id = ?",
                (rs, rowNum) -> {
                    Stock s = new Stock();
                    s.setId(rs.getLong("id"));
                    s.setProductName(rs.getString("product_name"));
                    s.setQuantity(rs.getInt("quantity"));
                    s.setVersion(rs.getInt("version"));
                    return s;
                },
                id
        );
    }

    public void updateQuantity(Long id, int quantity, int version) {
        jdbcTemplate.update(
                "UPDATE stock SET quantity = ?, version = version + 1 WHERE id = ? AND version = ?",
                quantity, id, version
        );
    }
}
