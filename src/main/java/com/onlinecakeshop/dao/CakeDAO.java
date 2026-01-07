
package com.onlinecakeshop.dao;

import com.onlinecakeshop.model.Cake;
import com.onlinecakeshop.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CakeDAO {
    public List<Cake> findAll() {
        List<Cake> list = new ArrayList<>();
        String sql = "SELECT * FROM cakes";
        try (Connection c = DBUtil.getConnection(); Statement s = c.createStatement(); ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                Cake cake = new Cake();
                cake.setCakeId(rs.getInt("cakeId"));
                cake.setCategoryId(rs.getInt("categoryId"));
                cake.setName(rs.getString("name"));
                cake.setFlavor(rs.getString("flavor"));
                cake.setSize(rs.getString("size"));
                cake.setPrice(rs.getDouble("price"));
                cake.setStock(rs.getInt("stock"));
                list.add(cake);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public Cake findById(int id) {
        String sql = "SELECT * FROM cakes WHERE cakeId=?";
        try (Connection c = DBUtil.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, id);
            try (ResultSet rs = p.executeQuery()) {
                if (rs.next()) {
                    Cake cake = new Cake();
                    cake.setCakeId(rs.getInt("cakeId"));
                    cake.setCategoryId(rs.getInt("categoryId"));
                    cake.setName(rs.getString("name"));
                    cake.setFlavor(rs.getString("flavor"));
                    cake.setSize(rs.getString("size"));
                    cake.setPrice(rs.getDouble("price"));
                    cake.setStock(rs.getInt("stock"));
                    return cake;
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
}
