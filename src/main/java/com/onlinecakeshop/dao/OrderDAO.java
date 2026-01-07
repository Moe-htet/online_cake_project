
package com.onlinecakeshop.dao;

import com.onlinecakeshop.model.Order;
import com.onlinecakeshop.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {

    public int createOrder(Order order) {
        String sql = "INSERT INTO orders (userId, deliveryAddress, status) VALUES (?,?,?)";
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            p.setInt(1, order.getUserId());
            p.setString(2, order.getDeliveryAddress());
            p.setString(3, order.getStatus() != null ? order.getStatus() : "Pending");
            p.executeUpdate();
            try (ResultSet rs = p.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }
}
