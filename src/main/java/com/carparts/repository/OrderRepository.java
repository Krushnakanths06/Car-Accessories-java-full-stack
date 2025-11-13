package com.carparts.repository;

import com.carparts.model.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrderRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // RowMapper to convert ResultSet to Order object
    private final RowMapper<Order> orderRowMapper = (rs, rowNum) -> {
        Order order = new Order();
        order.setName(rs.getString("name"));
        order.setAddress(rs.getString("address"));
        order.setQuantity(rs.getInt("quantity"));
        order.setPartname(rs.getString("partname"));
        return order;
    };

    // Create new order
    public boolean save(Order order) {
        String sql = "INSERT INTO orders (name, address, quantity, partname) VALUES (?, ?, ?, ?)";
        
        try {
            int rowsAffected = jdbcTemplate.update(sql,
                    order.getName(),
                    order.getAddress(),
                    order.getQuantity(),
                    order.getPartname());
            
            return rowsAffected > 0;
        } catch (Exception e) {
            System.err.println("Error saving order: " + e.getMessage());
            return false;
        }
    }

    // Get all orders
    public List<Order> findAll() {
        String sql = "SELECT * FROM orders";
        return jdbcTemplate.query(sql, orderRowMapper);
    }

    // Count total orders
    public int count() {
        String sql = "SELECT COUNT(*) FROM orders";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }

    // Find orders by part name
    public List<Order> findByPartname(String partname) {
        String sql = "SELECT * FROM orders WHERE partname = ?";
        return jdbcTemplate.query(sql, orderRowMapper, partname);
    }

    // Delete all orders (for testing)
    public void deleteAll() {
        String sql = "DELETE FROM orders";
        jdbcTemplate.update(sql);
    }
}