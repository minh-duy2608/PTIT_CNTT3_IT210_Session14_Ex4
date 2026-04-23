package com.restaurant.ex4.repository;

import com.restaurant.ex4.entity.Reservation;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class ReservationRepository {
    private final JdbcTemplate jdbcTemplate;

    public ReservationRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Reservation r) {
        jdbcTemplate.update(
                "INSERT INTO reservation(product_id, customer_name, quantity, expiry_time) VALUES (?,?,?,?)",
                r.getProductId(), r.getCustomerName(), r.getQuantity(), r.getExpiryTime()
        );
    }

    public void delete(Long id) {
        jdbcTemplate.update("DELETE FROM reservation WHERE id = ?", id);
    }

    public List<Reservation> findExpired(LocalDateTime now) {
        return jdbcTemplate.query(
                "SELECT * FROM reservation WHERE expiry_time < ?",
                (rs, rowNum) -> {
                    Reservation r = new Reservation();
                    r.setId(rs.getLong("id"));
                    r.setProductId(rs.getLong("product_id"));
                    r.setCustomerName(rs.getString("customer_name"));
                    r.setQuantity(rs.getInt("quantity"));
                    r.setExpiryTime(rs.getTimestamp("expiry_time").toLocalDateTime());
                    return r;
                },
                now
        );
    }
}
