package com.food_app.Servlets;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.food_app.DAOImpl.*;

public class LoginServlet extends HttpServlet {
	int count =3;
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html");
		// id =0;
		//UserDAOImpl.getUser(id);
		String oldPassword="h";
		 String username = req.getParameter("username");
	        String password = req.getParameter("password");
	        
	        PrintWriter out = resp.getWriter();

	        // Simple logic (use DB validation in real apps)
	        if (oldPassword.equals(password)) {
	            out.println("Login successful!");
	        } 
	        else if(count>0)
	        {
	            out.println("Invalid password" + count+"attempts left");
	            RequestDispatcher rd = req.getRequestDispatcher("login.html");
	            rd.include(req, resp);
	            count--;
	        }
	        else {
	        	out.print("Attempts over, contact admin");
	        }
		
	}
}
