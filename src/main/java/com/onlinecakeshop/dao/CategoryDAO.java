
package com.onlinecakeshop.dao;

import com.onlinecakeshop.model.Category;
import com.onlinecakeshop.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAO {
    public List<Category> findAll() {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM categories";
        try (Connection c = DBUtil.getConnection(); Statement s = c.createStatement(); ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                Category cat = new Category();
                cat.setCategoryId(rs.getInt("categoryId"));
                cat.setCategoryName(rs.getString("categoryName"));
                list.add(cat);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}
