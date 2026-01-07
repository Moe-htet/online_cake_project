
package com.onlinecakeshop.dao;

import com.onlinecakeshop.model.OrderItem;
import com.onlinecakeshop.util.DBUtil;
import java.sql.*;

public class OrderItemDAO {
    public boolean createItem(OrderItem item) {
        String sql = "INSERT INTO order_items (orderId,cakeId,quantity,customMessage,price) VALUES (?,?,?,?,?)";
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, item.getOrderId());
            p.setInt(2, item.getCakeId());
            p.setInt(3, item.getQuantity());
            p.setString(4, item.getCustomMessage());
            p.setDouble(5, item.getPrice());
            p.executeUpdate();
            return true;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
}
