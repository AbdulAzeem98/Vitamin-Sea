package com.food_app.Servlets;

import java.io.IOException;
import java.util.List;

import com.food_app.DAO.RestaurantDAO;
import com.food_app.DAOImpl.RestaurantDAOImpl;
import com.food_app.Models.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/home")
public class HomeServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		RestaurantDAO daoImpl =new RestaurantDAOImpl();
		List<Restaurant> allRestaurants = daoImpl.getAllRestaurants();
		
//		for (Restaurant restaurant : allRestaurants) {
//			System.out.println(restaurant);
//		}
		
		req.setAttribute("allRestaurants", allRestaurants);
		
		RequestDispatcher rd=req.getRequestDispatcher("Restaurant.jsp");
		rd.forward(req, resp);
		
	}
}
