package com.food_app.DAOImpl;

import java.sql.Timestamp;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.food_app.DAO.UserDAO;
import com.food_app.Models.User;
import com.food_app.Util.DBConnection;


public class UserDAOImpl implements UserDAO{

	private String INSERT = "INSERT into `User` (`userId`, `name`, "
			+ "`username`, `password`, `email`, `phoneNumber`, "
			+ "`address`, `role`, `createDate`, `lastLoginDate`) "
			+ "values(?,?,?,?,?,?,?,?,?,?)";

	private String UPDATE = "UPDATE `User` SET `name` = ?, `username`= ?,"
			+ "`password` = ?, `email` = ?, `phoneNumber`= ?, `address`= ?"
			+ "WHERE `userId` = ?";
	
	private String SELECT ="SELECT * from `User` WHERE `userId` = ?";
	
	private String SELECTALL = "SELECT * from User";
	
	 private final String DELETE = "DELETE FROM User WHERE userId = ?";

	@Override
	public List<User> getAllUsers() {
		User u =null;
		List<User> list = new ArrayList<User>();
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SELECTALL);)
		{

			
			ResultSet res = preparedStatement.executeQuery();
			
			while(res.next()) {
				int id1 = res.getInt("userId");
				String name=res.getString("name");
				String username=res.getString("username");
				String pass=res.getString("password");
				String email=res.getString("email");
				String ph=res.getString("phoneNumber");
				String address=res.getString("address");
				String role=res.getString("role");
				Timestamp cDate=res.getTimestamp("createDate");
				Timestamp lDate=res.getTimestamp("lastLoginDate");
				
				u=new User(id1, name, username, pass, email, ph, address, role, null, null);
				list.add(u);
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return list;
		
	}

	@Override
	public User getUser(int id) {
		User u =null;
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SELECT);)
		{

			preparedStatement.setInt(1, id);
			
			ResultSet res = preparedStatement.executeQuery();
			
			while(res.next()) {
				int id1 = res.getInt("userId");
				String name=res.getString("name");
				String username=res.getString("username");
				String pass=res.getString("password");
				String email=res.getString("email");
				String ph=res.getString("phoneNumber");
				String address=res.getString("address");
				String role=res.getString("role");
				Timestamp cDate=res.getTimestamp("createDate");
				Timestamp lDate=res.getTimestamp("lastLoginDate");
				
				u=new User(id1, name, username, pass, email, ph, address, role, cDate, lDate);
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return u;
	}

	@Override
	public void addUser(User user) {

		try(Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(INSERT);)
		{


			preparedStatement.setInt(1, user.getUserId());
			preparedStatement.setString(2, user.getName());
			preparedStatement.setString(3, user.getUsername());
			preparedStatement.setString(4, user.getPassword());
			preparedStatement.setString(5, user.getEmail());
			preparedStatement.setString(6, user.getPhoneNumber());
			preparedStatement.setString(7, user.getAddress());
			preparedStatement.setString(8, user.getRole());
			preparedStatement.setTimestamp(9, new Timestamp(System.currentTimeMillis()));
			preparedStatement.setTimestamp(10, new Timestamp(System.currentTimeMillis()));

			int res = preparedStatement.executeUpdate();
			System.out.println(res);
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void updateUser(User user) {
		try(Connection connection = DBConnection.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(UPDATE);)
		{

			preparedStatement.setString(1, user.getName());
			preparedStatement.setString(2, user.getUsername());
			preparedStatement.setString(3, user.getPassword());
			preparedStatement.setString(4, user.getEmail());
			preparedStatement.setString(5, user.getPhoneNumber());
			preparedStatement.setString(6, user.getAddress());
			preparedStatement.setInt(7, user.getUserId());

			int res = preparedStatement.executeUpdate();
			System.out.println(res);
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void deleteUser(int id) {
		try (Connection con = DBConnection.getConnection();
	            PreparedStatement stmt = con.prepareStatement(DELETE)) {
	            stmt.setInt(1, id);
	            stmt.executeUpdate();
	        }
		catch (SQLException e) {
	            e.printStackTrace();
	        }

	}

}

