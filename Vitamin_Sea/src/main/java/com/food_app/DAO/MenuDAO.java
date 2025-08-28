package com.food_app.DAO;

import java.util.List;
import com.food_app.Models.Menu;

public interface MenuDAO {
    List<Menu> getMenuByRestaurantId(int restaurantId);
    void addMenu(Menu menu);
    void updateMenu(Menu menu);
    void deleteMenu(int menuId);
    Menu getMenuById(int menuId);
}