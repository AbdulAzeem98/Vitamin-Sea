package com.food_app.DAOImpl;

import java.sql.*;
import java.util.*;
import com.food_app.DAO.MenuDAO;
import com.food_app.Models.Menu;
import com.food_app.Util.DBConnection;

public class MenuDAOImpl implements MenuDAO {
    private final String SELECT_BY_RESTAURANT = "SELECT * FROM Menu WHERE restaurantId = ?";
    private final String SELECT_BY_ID = "SELECT * FROM Menu WHERE menuId = ?";
    private final String INSERT = "INSERT INTO Menu VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    private final String UPDATE = "UPDATE Menu SET itemName=?, description=?, price=?, isAvailable=?, ratings=?, imagePath=? WHERE menuId=?";
    private final String DELETE = "DELETE FROM Menu WHERE menuId = ?";

    @Override
    public List<Menu> getMenuByRestaurantId(int restaurantId) {
        List<Menu> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(SELECT_BY_RESTAURANT)) {
            stmt.setInt(1, restaurantId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Menu m = new Menu(
                    rs.getInt("menuId"),
                    rs.getInt("restaurantId"),
                    rs.getString("itemName"),
                    rs.getString("description"),
                    rs.getInt("price"),
                    rs.getBoolean("isAvailable"),
                    rs.getFloat("ratings"),
                    rs.getString("imagePath")
                );
                list.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Menu getMenuById(int menuId) {
        Menu m = null;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(SELECT_BY_ID)) {
            stmt.setInt(1, menuId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                m = new Menu(
                    rs.getInt("menuId"),
                    rs.getInt("restaurantId"),
                    rs.getString("itemName"),
                    rs.getString("description"),
                    rs.getInt("price"),
                    rs.getBoolean("isAvailable"),
                    rs.getFloat("ratings"),
                    rs.getString("imagePath")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return m;
    }

    @Override
    public void addMenu(Menu m) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(INSERT)) {
            stmt.setInt(1, m.getMenuId());
            stmt.setInt(2, m.getRestaurantId());
            stmt.setString(3, m.getItemName());
            stmt.setString(4, m.getDescription());
            stmt.setInt(5, m.getPrice());
            stmt.setBoolean(6, m.isAvailable());
            stmt.setFloat(7, m.getRatings());
            stmt.setString(8, m.getImagePath());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateMenu(Menu m) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(UPDATE)) {
            stmt.setString(1, m.getItemName());
            stmt.setString(2, m.getDescription());
            stmt.setInt(3, m.getPrice());
            stmt.setBoolean(4, m.isAvailable());
            stmt.setFloat(5, m.getRatings());
            stmt.setString(6, m.getImagePath());
            stmt.setInt(7, m.getMenuId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteMenu(int menuId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(DELETE)) {
            stmt.setInt(1, menuId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
