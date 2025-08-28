package com.food_app.Servlets;

import java.io.IOException;
import java.util.List;

import jakarta.security.auth.message.callback.PrivateKeyCallback.Request;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.food_app.DAO.*;
import com.food_app.DAOImpl.*;
import com.food_app.Models.Menu;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		int restId = Integer.parseInt(req.getParameter("restaurantId"));
		MenuDAO  daoImpl = new MenuDAOImpl();
		
		List<Menu> allMenusByRestaurant = daoImpl.getMenuByRestaurantId(restId);
		
		
		
		req.setAttribute("allMenusByRestaurant", allMenusByRestaurant);
		
		RequestDispatcher rd = req.getRequestDispatcher("Menu.jsp");
		rd.forward(req, resp); 
	}

}
