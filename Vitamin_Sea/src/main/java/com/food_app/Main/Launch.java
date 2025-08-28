package com.food_app.Main;

import java.util.List;
import java.util.Scanner;
import com.food_app.Models.*;
import com.food_app.DAO.*;
import com.food_app.DAOImpl.*;

public class Launch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//for adding the users
		/*System.out.println("Enter the id");
		int id = sc.nextInt();
		System.out.println("Enter the name");
		String name = sc.next();
		System.out.println("Enter the username");
		String userName = sc.next();
		System.out.println("Enter the password");
		String password = sc.next();
		System.out.println("Enter the email");
		String email = sc.next();
		System.out.println("Enter the phonenumber");
		String phonenumber = sc.next();
		System.out.println("Enter the address");
		String address = sc.next();
		System.out.println("Enter the role");
		String role = sc.next();
		
		User user = new User(id, name, userName, password, email, phonenumber, address, role);
		
		UserDAO impl = new UserDAOImpl();
		
		impl.addUser(user);*/
		
		//getting the user
		/*System.out.println("Enter the user id to make changes");
		int id = sc.nextInt();
		
		UserDAO impl = new UserDAOImpl();
		User user=impl.getUser(id);
		
		//updaing the user
		user.setPassword("5678");
		
		impl.updateUser(user);*/
		
		//Getting all the users
		/*UserDAO impl = new UserDAOImpl();
		List<User> allUsers = impl.getAllUsers();
		
		for (User user : allUsers) {
			System.out.println(user);
		}*/
		
		// Deleting a user
		System.out.println("Enter the user ID to delete:");
		int idToDelete = sc.nextInt();

		UserDAO userDAO = new UserDAOImpl();
		userDAO.deleteUser(idToDelete);

		System.out.println("User with ID " + idToDelete + " has been deleted.");

	}

}

