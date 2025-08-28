package com.food_app.DAO;


import java.util.List;
import com.food_app.Models.User;
	public interface UserDAO {
		
		 List<User> getAllUsers();
		 
		 User getUser(int id);
		
		 void addUser(User user);
		 
		 void updateUser(User user);
		 
		 void deleteUser(int id);
	}


