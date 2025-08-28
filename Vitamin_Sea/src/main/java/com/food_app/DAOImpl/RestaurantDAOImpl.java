package com.food_app.DAOImpl;

import java.sql.*;
import java.util.*;
import java.util.jar.Attributes.Name;

import com.food_app.DAO.RestaurantDAO;
import com.food_app.Models.Restaurant;
import com.food_app.Util.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {
    private final String SELECT_ALL = "SELECT * FROM Restaurant";
    private final String SELECT_BY_ID = "SELECT * FROM Restaurant WHERE restaurantId = ?";
    private final String INSERT = "INSERT INTO Restaurant VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private final String UPDATE = "UPDATE Restaurant SET name=?, address=?, phoneNumber=?, cuisineType=?, deliveryTime=?, adminUserId=?, rating=?, isActive=?, imagePath=? WHERE restaurantId=?";
    private final String DELETE = "DELETE FROM Restaurant WHERE restaurantId = ?";

    @Override
    public List<Restaurant> getAllRestaurants() {
        List<Restaurant> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(SELECT_ALL);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Restaurant r = new Restaurant(
                    rs.getInt("restaurantId"),
                    rs.getString("name"),
                    rs.getString("address"),
                    rs.getString("phoneNumber"),
                    rs.getString("cuisineType"),
                    rs.getString("deliveryTime"),
                    rs.getInt("adminUserId"),
                    rs.getFloat("rating"),
                    rs.getBoolean("isActive"),
                    rs.getString("imagePath")
                );
                list.add(r);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Restaurant getRestaurantById(int id) {
        Restaurant r = null;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(SELECT_BY_ID)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                r = new Restaurant(
                    rs.getInt("restaurantId"),
                    rs.getString("name"),
                    rs.getString("address"),
                    rs.getString("phoneNumber"),
                    rs.getString("cuisineType"),
                    rs.getString("deliveryTime"),
                    rs.getInt("adminUserId"),
                    rs.getFloat("rating"),
                    rs.getBoolean("isActive"),
                    rs.getString("imagePath")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return r;
    }

    @Override
    public void addRestaurant(Restaurant r) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(INSERT)) {
            stmt.setInt(1, r.getRestaurantId());
            stmt.setString(2, r.getName());
            stmt.setString(3, r.getAddress());
            stmt.setString(4, r.getPhoneNumber());
            stmt.setString(5, r.getCuisineType());
            stmt.setString(6, r.getDeliveryTime());
            stmt.setInt(7, r.getAdminUserId());
            stmt.setFloat(8, r.getRating());
            stmt.setBoolean(9, r.isActive());
            stmt.setString(10, r.getImagePath());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateRestaurant(Restaurant r) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(UPDATE)) {
            stmt.setString(1, r.getName());
            stmt.setString(2, r.getAddress());
            stmt.setString(3, r.getPhoneNumber());
            stmt.setString(4, r.getCuisineType());
            stmt.setString(5, r.getDeliveryTime());
            stmt.setInt(6, r.getAdminUserId());
            stmt.setFloat(7, r.getRating());
            stmt.setBoolean(8, r.isActive());
            stmt.setString(9, r.getImagePath());
            stmt.setInt(10, r.getRestaurantId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteRestaurant(int id) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(DELETE)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
}

